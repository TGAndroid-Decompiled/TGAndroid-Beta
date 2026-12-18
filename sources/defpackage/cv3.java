package defpackage;
public final class cv3 implements my3 {
    public final byte a;
    public String b;

    public cv3(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public static cv3 c(jd8 jd8Var) {
        String str;
        String str2;
        jd8Var.O(2);
        int A = jd8Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((jd8Var.A() >> 3) & 31);
        if (i != 4 && i != 5 && i != 7 && i != 8) {
            if (i == 9) {
                str = "dvav";
            } else if (i == 10) {
                str = "dav1";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        StringBuilder sb = new StringBuilder(str);
        String str3 = ".";
        if (i >= 10) {
            str2 = ".";
        } else {
            str2 = ".0";
        }
        sb.append(str2);
        sb.append(i);
        if (A2 < 10) {
            str3 = ".0";
        }
        sb.append(str3);
        sb.append(A2);
        return new cv3(sb.toString(), (byte) 0);
    }

    @Override
    public final int a(int i) {
        return -1;
    }

    @Override
    public final boolean b(int i) {
        return false;
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override
    public final int length() {
        return this.b.length();
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            case 2:
            default:
                return super.toString();
            case 3:
                return "<" + this.b + '>';
        }
    }
}
