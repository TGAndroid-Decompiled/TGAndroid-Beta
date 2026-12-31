package defpackage;
public final class pq0 extends r57 {
    public final sq0 p;

    public pq0(sq0 sq0Var) {
        this.p = sq0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
