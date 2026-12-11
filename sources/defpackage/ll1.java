package defpackage;
public final class ll1 extends kl1 {
    public final byte a;
    public final char b;

    public ll1(char c, byte b) {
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
    public final ol1 c() {
        switch (this.a) {
            case 0:
                return new ll1(this.b, (byte) 1);
            default:
                return new ll1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + ol1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + ol1.d(c) + "')";
        }
    }
}
