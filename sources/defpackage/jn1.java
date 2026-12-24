package defpackage;
public final class jn1 extends hn1 {
    public final char a;
    public final char b;

    public jn1(char c, char c2) {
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
        return "CharMatcher.anyOf(\"" + ln1.d(this.a) + ln1.d(this.b) + "\")";
    }
}
