package defpackage;
public final class lm1 extends jm1 {
    public final char a;
    public final char b;

    public lm1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + nm1.d(this.a) + nm1.d(this.b) + "\")";
    }
}
