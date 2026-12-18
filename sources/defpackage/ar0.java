package defpackage;
public final class ar0 extends fe7 {
    public final dr0 p;

    public ar0(dr0 dr0Var) {
        this.p = dr0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
