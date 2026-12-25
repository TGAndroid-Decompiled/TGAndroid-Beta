package defpackage;
public final class tf2 extends qo {
    public final dg2 p;

    public tf2(dg2 dg2Var) {
        this.p = dg2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
