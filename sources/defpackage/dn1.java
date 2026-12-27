package defpackage;
public final class dn1 extends bn1 {
    public final char a;
    public final char b;

    public dn1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + fn1.d(this.a) + fn1.d(this.b) + "\")";
    }
}
