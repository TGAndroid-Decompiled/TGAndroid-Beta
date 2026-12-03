package defpackage;
public final class nk2 implements rsa {
    public final lk2 a;
    public final pk2 b;

    public nk2(pk2 pk2Var, lk2 lk2Var) {
        this.b = pk2Var;
        this.a = lk2Var;
    }

    @Override
    public final void k(int i) {
        pk2 pk2Var = this.b;
        pk2Var.p1 = i;
        pk2Var.z0(true);
    }

    @Override
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        lk2 lk2Var = this.a;
        lk2Var.z(0 - lk2Var.getScrollX(), measuredHeight - lk2Var.getScrollY(), false);
    }
}
