package defpackage;

import java.util.Arrays;
public class ml1 extends rl1 {
    public final byte a = 0;
    public final Object b;

    public ml1(String str) {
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
                return !((rl1) obj).b(c);
        }
    }

    @Override
    public final rl1 c() {
        switch (this.a) {
            case 1:
                return (rl1) this.b;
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
                    sb.append(rl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((rl1) obj) + ".negate()";
        }
    }

    public ml1(rl1 rl1Var) {
        this.b = rl1Var;
    }
}
