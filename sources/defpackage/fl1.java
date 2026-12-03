package defpackage;
public final class fl1 extends dl1 {
    public final char a;
    public final char b;

    public fl1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + hl1.d(this.a) + hl1.d(this.b) + "\")";
    }
}
