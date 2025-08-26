import java.util.*;

public class NumberSystemConverter {

    // Q1(a)
    private static String toBinary(int n) {
        return Integer.toBinaryString(n);
    }

    private static String toHex(int n) {
        return Integer.toHexString(n).toUpperCase(Locale.ROOT);
    }

    // Q1(b)
    private static class BinaryFractionResult {
        final String binary;
        final boolean isExact;
        BinaryFractionResult(String b, boolean e){ this.binary=b; this.isExact=e; }
    }

    private static BinaryFractionResult decimalToBinary(double value, int maxBits) {
        long integerPart = (long) Math.floor(value);
        double fractionalPart = value - integerPart;

        String intBin = Long.toBinaryString(integerPart);

        StringBuilder fracBits = new StringBuilder();
        boolean exact = false;
        double f = fractionalPart;
        for (int i = 0; i < maxBits; i++) {
            f *= 2.0;
            if (f >= 1.0 - 1e-12) {
                fracBits.append('1');
                f -= 1.0;
            } else {
                fracBits.append('0');
            }
            if (Math.abs(f) < 1e-12) {
                exact = true;
                break;
            }
        }

        String binary;
        if (fracBits.length() == 0) {
            binary = intBin;
        } else {
            binary = intBin + "." + fracBits.toString();
        }
        return new BinaryFractionResult(binary, exact);
    }

    private static double roundTo3dp(double x) {
        return Math.round(x * 1000.0) / 1000.0;
    }

    private static String formatDecimal(double x) {
        if (Math.abs(x - Math.rint(x)) < 1e-12) return String.format(Locale.ROOT, "%.0f", x);
        if (Math.abs(x * 10 - Math.rint(x * 10)) < 1e-12) return String.format(Locale.ROOT, "%.1f", x);
        if (Math.abs(x * 100 - Math.rint(x * 100)) < 1e-12) return String.format(Locale.ROOT, "%.2f", x);
        return String.format(Locale.ROOT, "%.3f", x);
    }

    public static void main(String[] args) {
        // Q1(a)
        System.out.println("Q1(a) – Decimal to Binary & Hexadecimal");
        System.out.printf("%-6s %-14s %-24s %-16s%n", "S/No.", "Decimal", "Binary", "Hexadecimal");

        int[] numbers = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,31,100,255,256};
        for (int i = 0; i < numbers.length; i++) {
            int d = numbers[i];
            String bin = toBinary(d);
            String hex = toHex(d);
            System.out.printf(Locale.ROOT, "%-6d %-14d %-24s %-16s%n", i+1, d, bin, hex);
        }

        System.out.println();

        // Q1(b)
        System.out.println("Q1(b) – 30 Random Decimal Numbers (≤3dp) to Binary");
        System.out.printf("%-6s %-16s %-28s %-14s%n", "S/No.", "Decimal Number", "Binary Number", "Remarks");

        Random rng = new Random();
        final int COUNT = 30;
        final int MAX_INT = 255;
        final int MAX_BITS = 5;

        for (int i = 1; i <= COUNT; i++) {
            int intPart = rng.nextInt(MAX_INT + 1);
            int milli = rng.nextInt(1000);
            double value = intPart + (milli / 1000.0);
            value = roundTo3dp(value);

            BinaryFractionResult res = decimalToBinary(value, MAX_BITS);
            String remark = res.isExact ? "Exactly" : "Approximate";

            String bin = res.binary;
            if (!res.isExact && bin.contains(".")) {
                int dot = bin.indexOf('.') + 1;
                int have = bin.length() - dot;
                if (have < MAX_BITS) {
                    StringBuilder sb = new StringBuilder(bin);
                    for (int k = 0; k < (MAX_BITS - have); k++) sb.append('0');
                    bin = sb.toString();
                }
            }

            System.out.printf(Locale.ROOT, "%-6d %-16s %-28s %-14s%n", i, formatDecimal(value), bin, remark);
        }
    }
}
