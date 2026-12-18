package defpackage;
public final class re2 extends pn {
    public final bf2 p;

    public re2(bf2 bf2Var) {
        this.p = bf2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}
