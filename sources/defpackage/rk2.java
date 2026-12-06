package defpackage;
public final class rk2 implements mua {
    public final pk2 a;
    public final tk2 b;

    public rk2(tk2 tk2Var, pk2 pk2Var) {
        this.b = tk2Var;
        this.a = pk2Var;
    }

    @Override
    public final void j(int i) {
        tk2 tk2Var = this.b;
        tk2Var.p1 = i;
        tk2Var.z0(true);
    }

    @Override
    public final void n() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        pk2 pk2Var = this.a;
        pk2Var.z(0 - pk2Var.getScrollX(), measuredHeight - pk2Var.getScrollY(), false);
    }
}
