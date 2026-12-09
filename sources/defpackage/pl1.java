package defpackage;
public final class pl1 extends nl1 {
    public final char a;
    public final char b;

    public pl1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + rl1.d(this.a) + rl1.d(this.b) + "\")";
    }
}
