package defpackage;
public final class ol1 extends vl1 {
    public final vl1 a;
    public final vl1 b;

    public ol1(vl1 vl1Var, vl1 vl1Var2) {
        this.a = vl1Var;
        vl1Var2.getClass();
        this.b = vl1Var2;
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
