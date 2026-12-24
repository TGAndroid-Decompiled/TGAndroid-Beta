package defpackage;
public final class nd2 extends on {
    public final yd2 p;

    public nd2(yd2 yd2Var) {
        this.p = yd2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
