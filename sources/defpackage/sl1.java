package defpackage;
public final class sl1 extends ql1 {
    public final char a;
    public final char b;

    public sl1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + ul1.d(this.a) + ul1.d(this.b) + "\")";
    }
}
