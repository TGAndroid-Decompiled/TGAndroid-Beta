package defpackage;
public final class rk1 extends pk1 {
    public final char a;
    public final char b;

    public rk1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override
    public final boolean b(char c) {
        if (c != this.a && c != this.b) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + tk1.d(this.a) + tk1.d(this.b) + "\")";
    }
}
