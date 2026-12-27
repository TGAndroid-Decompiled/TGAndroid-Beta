package defpackage;
public final class vr0 extends jf7 {
    public final yr0 p;

    public vr0(yr0 yr0Var) {
        this.p = yr0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
