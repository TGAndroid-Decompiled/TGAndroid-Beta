package defpackage;
public final class hn1 extends fn1 {
    public final char a;
    public final char b;

    public hn1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + jn1.d(this.a) + jn1.d(this.b) + "\")";
    }
}
