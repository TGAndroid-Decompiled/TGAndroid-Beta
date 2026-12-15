package defpackage;
public final class hl2 implements rwa {
    public final fl2 a;
    public final jl2 b;

    public hl2(jl2 jl2Var, fl2 fl2Var) {
        this.b = jl2Var;
        this.a = fl2Var;
    }

    @Override
    public final void k(int i) {
        jl2 jl2Var = this.b;
        jl2Var.p1 = i;
        jl2Var.z0(true);
    }

    @Override
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        fl2 fl2Var = this.a;
        fl2Var.z(0 - fl2Var.getScrollX(), measuredHeight - fl2Var.getScrollY(), false);
    }
}
