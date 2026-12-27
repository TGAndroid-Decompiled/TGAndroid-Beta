package defpackage;
public final class cn1 extends bn1 {
    public final byte a;
    public final char b;

    public cn1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override
    public final boolean b(char c) {
        switch (this.a) {
            case 0:
                if (c == this.b) {
                    return true;
                }
                return false;
            default:
                if (c != this.b) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final fn1 c() {
        switch (this.a) {
            case 0:
                return new cn1(this.b, (byte) 1);
            default:
                return new cn1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + fn1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + fn1.d(c) + "')";
        }
    }
}
