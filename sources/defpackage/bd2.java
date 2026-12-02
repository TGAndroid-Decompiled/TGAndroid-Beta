package defpackage;
public final class bd2 extends bn {
    public final ld2 p;

    public bd2(ld2 ld2Var) {
        this.p = ld2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
