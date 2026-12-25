package defpackage;
public final class vo3 extends bi6 {
    public final dq3 I;
    public final wo3 J;

    public vo3(wo3 wo3Var, dq3 dq3Var) {
        this.J = wo3Var;
        this.I = dq3Var;
    }

    @Override
    public final int Q0() {
        dq3 dq3Var = this.I;
        if (dq3Var.s == 0 && this.J.d0.F3() && dq3Var.w == 2) {
            return 1;
        }
        return 0;
    }
}
