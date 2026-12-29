package defpackage;
public final class tl1 extends rl1 {
    public final char a;
    public final char b;

    public tl1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + vl1.d(this.a) + vl1.d(this.b) + "\")";
    }
}
