package defpackage;
public final class bk1 extends dk1 {
    public static final bk1 c = new bk1("CharMatcher.any()", (byte) 0);
    public static final bk1 d = new bk1("CharMatcher.ascii()", (byte) 1);
    public static final bk1 e = new bk1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final bk1 f = new bk1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final byte b;

    public bk1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override
    public final boolean b(char c2) {
        switch (this.b) {
            case 0:
                return true;
            case 1:
                if (c2 <= 127) {
                    return true;
                }
                return false;
            case 2:
                if (c2 > 31 && (c2 < 127 || c2 > 159)) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final hk1 c() {
        switch (this.b) {
            case 0:
                return f;
            case 3:
                return c;
            default:
                return super.c();
        }
    }

    public final String toString() {
        return this.a;
    }
}
