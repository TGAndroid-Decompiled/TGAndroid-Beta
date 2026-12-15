package defpackage;
public final class od2 extends on {
    public final yd2 p;

    public od2(yd2 yd2Var) {
        this.p = yd2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
