package defpackage;
public final class vk2 implements dva {
    public final tk2 a;
    public final xk2 b;

    public vk2(xk2 xk2Var, tk2 tk2Var) {
        this.b = xk2Var;
        this.a = tk2Var;
    }

    @Override
    public final void k(int i) {
        xk2 xk2Var = this.b;
        xk2Var.p1 = i;
        xk2Var.z0(true);
    }

    @Override
    public final void n() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        tk2 tk2Var = this.a;
        tk2Var.z(0 - tk2Var.getScrollX(), measuredHeight - tk2Var.getScrollY(), false);
    }
}
