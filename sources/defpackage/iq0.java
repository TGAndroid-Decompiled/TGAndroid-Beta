package defpackage;
public final class iq0 extends r97 {
    public final lq0 p;

    public iq0(lq0 lq0Var) {
        this.p = lq0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
