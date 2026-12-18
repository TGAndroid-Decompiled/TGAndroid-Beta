package defpackage;
public final class aj2 extends pg3 {
    public final ro F = new ro((int[]) null);
    public final mj2 G;

    public aj2(mj2 mj2Var) {
        this.G = mj2Var;
    }

    @Override
    public final void N() {
        this.F.e();
    }

    @Override
    public final void O() {
        this.G.c.invalidate();
    }

    @Override
    public final void P(co9 co9Var) {
        this.G.c.invalidate();
    }

    @Override
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            this.F.d();
        }
        super.m();
    }
}
