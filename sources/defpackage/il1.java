package defpackage;
public final class il1 extends kl1 {
    public static final il1 c = new il1("CharMatcher.any()", (byte) 0);
    public static final il1 d = new il1("CharMatcher.ascii()", (byte) 1);
    public static final il1 e = new il1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final il1 f = new il1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final byte b;

    public il1(String str, byte b) {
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
    public final ol1 c() {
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
