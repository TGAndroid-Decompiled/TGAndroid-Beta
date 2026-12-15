package defpackage;
public final class fl3 extends ob6 {
    public final nm3 I;
    public final gl3 J;

    public fl3(gl3 gl3Var, nm3 nm3Var) {
        this.J = gl3Var;
        this.I = nm3Var;
    }

    @Override
    public final int Q0() {
        nm3 nm3Var = this.I;
        if (nm3Var.s == 0 && this.J.a0.y3() && nm3Var.w == 2) {
            return 1;
        }
        return 0;
    }
}
