package defpackage;
public final class mk2 implements qsa {
    public final kk2 a;
    public final ok2 b;

    public mk2(ok2 ok2Var, kk2 kk2Var) {
        this.b = ok2Var;
        this.a = kk2Var;
    }

    @Override
    public final void k(int i) {
        ok2 ok2Var = this.b;
        ok2Var.p1 = i;
        ok2Var.z0(true);
    }

    @Override
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        kk2 kk2Var = this.a;
        kk2Var.z(0 - kk2Var.getScrollX(), measuredHeight - kk2Var.getScrollY(), false);
    }
}
