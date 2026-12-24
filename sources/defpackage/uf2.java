package defpackage;
public final class uf2 extends qo {
    public final eg2 p;

    public uf2(eg2 eg2Var) {
        this.p = eg2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
