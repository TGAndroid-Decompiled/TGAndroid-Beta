package defpackage;
public final class eq0 extends w67 {
    public final hq0 p;

    public eq0(hq0 hq0Var) {
        this.p = hq0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
