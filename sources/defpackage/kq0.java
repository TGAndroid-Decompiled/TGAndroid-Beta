package defpackage;
public final class kq0 extends m87 {
    public final nq0 p;

    public kq0(nq0 nq0Var) {
        this.p = nq0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
