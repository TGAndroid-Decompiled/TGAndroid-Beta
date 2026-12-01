package defpackage;
public final class sg2 extends fd3 {
    public final on F = new on((int[]) null);
    public final eh2 G;

    public sg2(eh2 eh2Var) {
        this.G = eh2Var;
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
    public final void P(zc9 zc9Var) {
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
