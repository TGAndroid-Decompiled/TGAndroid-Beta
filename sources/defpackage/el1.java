package defpackage;
public final class el1 extends cl1 {
    public final char a;
    public final char b;

    public el1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + gl1.d(this.a) + gl1.d(this.b) + "\")";
    }
}
