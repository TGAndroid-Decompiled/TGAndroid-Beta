package defpackage;
public final class dl1 extends bl1 {
    public final char a;
    public final char b;

    public dl1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + fl1.d(this.a) + fl1.d(this.b) + "\")";
    }
}
