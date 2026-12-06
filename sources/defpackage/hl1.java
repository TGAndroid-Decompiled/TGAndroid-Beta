package defpackage;

import java.util.Arrays;
public class hl1 extends ml1 {
    public final byte a = 0;
    public final Object b;

    public hl1(String str) {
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
                return !((ml1) obj).b(c);
        }
    }

    @Override
    public final ml1 c() {
        switch (this.a) {
            case 1:
                return (ml1) this.b;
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
                    sb.append(ml1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((ml1) obj) + ".negate()";
        }
    }

    public hl1(ml1 ml1Var) {
        this.b = ml1Var;
    }
}
