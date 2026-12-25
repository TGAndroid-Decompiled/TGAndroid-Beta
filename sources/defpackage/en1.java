package defpackage;

import java.util.Arrays;
public class en1 extends jn1 {
    public final byte a = 0;
    public final Object b;

    public en1(String str) {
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
                return !((jn1) obj).b(c);
        }
    }

    @Override
    public final jn1 c() {
        switch (this.a) {
            case 1:
                return (jn1) this.b;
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
                    sb.append(jn1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((jn1) obj) + ".negate()";
        }
    }

    public en1(jn1 jn1Var) {
        this.b = jn1Var;
    }
}
