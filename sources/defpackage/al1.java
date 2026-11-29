package defpackage;

import java.util.Arrays;
public class al1 extends fl1 {
    public final byte a = 1;
    public final Object b;

    public al1(String str) {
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
                return !((fl1) obj).b(c);
        }
    }

    @Override
    public final fl1 c() {
        switch (this.a) {
            case 1:
                return (fl1) this.b;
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
                    sb.append(fl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((fl1) obj) + ".negate()";
        }
    }

    public al1(fl1 fl1Var) {
        this.b = fl1Var;
    }
}
