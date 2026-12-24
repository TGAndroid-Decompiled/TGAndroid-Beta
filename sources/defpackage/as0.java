package defpackage;
public final class as0 extends sf7 {
    public final ds0 p;

    public as0(ds0 ds0Var) {
        this.p = ds0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
