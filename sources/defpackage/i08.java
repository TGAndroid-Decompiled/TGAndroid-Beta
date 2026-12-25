package defpackage;
public final class i08 extends bi6 {
    public final int I;
    public final j08 J;

    public i08(j08 j08Var, int i) {
        super(1, false);
        this.J = j08Var;
        this.I = i;
    }

    @Override
    public final boolean e() {
        if (!this.J.F3.b1(this.I) && super.e()) {
            return true;
        }
        return false;
    }
}
