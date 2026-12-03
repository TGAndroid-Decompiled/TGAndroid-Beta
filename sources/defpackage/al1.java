package defpackage;
public final class al1 extends hl1 {
    public final hl1 a;
    public final hl1 b;

    public al1(hl1 hl1Var, hl1 hl1Var2) {
        this.a = hl1Var;
        hl1Var2.getClass();
        this.b = hl1Var2;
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
