package defpackage;
public final class asc extends oz4 {
    public final dm1 E;

    public asc(dm1 dm1Var, dm1 dm1Var2) {
        super(dm1Var, 1.0f);
        this.E = dm1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
