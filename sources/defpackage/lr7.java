package defpackage;
public final class lr7 extends l96 {
    public final int I;
    public final mr7 J;

    public lr7(mr7 mr7Var, int i) {
        super(1, false);
        this.J = mr7Var;
        this.I = i;
    }

    @Override
    public final boolean e() {
        if (!this.J.F3.T0(this.I) && super.e()) {
            return true;
        }
        return false;
    }
}
