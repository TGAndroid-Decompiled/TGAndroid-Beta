package defpackage;
public final class ld2 extends on {
    public final vd2 p;

    public ld2(vd2 vd2Var) {
        this.p = vd2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
