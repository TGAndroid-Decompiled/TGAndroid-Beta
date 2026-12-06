package defpackage;
public final class kl1 extends il1 {
    public final char a;
    public final char b;

    public kl1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + ml1.d(this.a) + ml1.d(this.b) + "\")";
    }
}
