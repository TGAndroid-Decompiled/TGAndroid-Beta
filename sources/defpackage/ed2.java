package defpackage;
public final class ed2 extends ao {
    public final od2 p;

    public ed2(od2 od2Var) {
        this.p = od2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
