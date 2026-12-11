package defpackage;
public final class hxc extends x25 {
    public final mm1 E;

    public hxc(mm1 mm1Var, mm1 mm1Var2) {
        super(mm1Var, 1.0f);
        this.E = mm1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
