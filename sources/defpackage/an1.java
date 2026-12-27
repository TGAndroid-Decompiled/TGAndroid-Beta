package defpackage;

import java.util.Arrays;
public class an1 extends fn1 {
    public final byte a = 1;
    public final Object b;

    public an1(String str) {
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
                return !((fn1) obj).b(c);
        }
    }

    @Override
    public final fn1 c() {
        switch (this.a) {
            case 1:
                return (fn1) this.b;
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
                    sb.append(fn1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((fn1) obj) + ".negate()";
        }
    }

    public an1(fn1 fn1Var) {
        this.b = fn1Var;
    }
}
