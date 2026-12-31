package defpackage;
public final class al1 extends yk1 {
    public final char a;
    public final char b;

    public al1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + cl1.d(this.a) + cl1.d(this.b) + "\")";
    }
}
