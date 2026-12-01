package defpackage;
public final class mp0 extends l57 {
    public final pp0 p;

    public mp0(pp0 pp0Var) {
        this.p = pp0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
