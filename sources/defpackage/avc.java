package defpackage;
public final class avc extends f15 {
    public final fm1 E;

    public avc(fm1 fm1Var, fm1 fm1Var2) {
        super(fm1Var, 1.0f);
        this.E = fm1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
