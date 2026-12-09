package defpackage;
public final class qxc extends x25 {
    public final pm1 E;

    public qxc(pm1 pm1Var, pm1 pm1Var2) {
        super(pm1Var, 1.0f);
        this.E = pm1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
