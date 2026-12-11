package defpackage;
public final class ml1 extends kl1 {
    public final char a;
    public final char b;

    public ml1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + ol1.d(this.a) + ol1.d(this.b) + "\")";
    }
}
