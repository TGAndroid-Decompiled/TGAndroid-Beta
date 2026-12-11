package defpackage;
public final class hl1 extends ol1 {
    public final ol1 a;
    public final ol1 b;

    public hl1(ol1 ol1Var, ol1 ol1Var2) {
        this.a = ol1Var;
        ol1Var2.getClass();
        this.b = ol1Var2;
    }

    @Override
    public final boolean b(char c) {
        if (this.a.b(c) && this.b.b(c)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
