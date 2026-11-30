package defpackage;

import java.util.Arrays;
public class ck1 extends hk1 {
    public final byte a = 1;
    public final Object b;

    public ck1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (Arrays.binarySearch((char[]) obj, c) >= 0) {
                    return true;
                }
                return false;
            default:
                return !((hk1) obj).b(c);
        }
    }

    @Override
    public final hk1 c() {
        switch (this.a) {
            case 1:
                return (hk1) this.b;
            default:
                return super.c();
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                for (char c : (char[]) obj) {
                    sb.append(hk1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((hk1) obj) + ".negate()";
        }
    }

    public ck1(hk1 hk1Var) {
        this.b = hk1Var;
    }
}
