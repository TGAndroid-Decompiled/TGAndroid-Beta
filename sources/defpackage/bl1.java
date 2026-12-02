package defpackage;

import java.util.Arrays;
public class bl1 extends gl1 {
    public final byte a = 1;
    public final Object b;

    public bl1(String str) {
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
                return !((gl1) obj).b(c);
        }
    }

    @Override
    public final gl1 c() {
        switch (this.a) {
            case 1:
                return (gl1) this.b;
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
                    sb.append(gl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((gl1) obj) + ".negate()";
        }
    }

    public bl1(gl1 gl1Var) {
        this.b = gl1Var;
    }
}
