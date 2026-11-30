package defpackage;
public final class fk1 extends dk1 {
    public final char a;
    public final char b;

    public fk1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + hk1.d(this.a) + hk1.d(this.b) + "\")";
    }
}
