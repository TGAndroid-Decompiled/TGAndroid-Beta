package defpackage;
public final class ak1 extends hk1 {
    public final hk1 a;
    public final hk1 b;

    public ak1(hk1 hk1Var, hk1 hk1Var2) {
        this.a = hk1Var;
        hk1Var2.getClass();
        this.b = hk1Var2;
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
