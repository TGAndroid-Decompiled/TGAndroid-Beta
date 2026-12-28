package defpackage;
public final class jl6 implements re {
    public final byte a;
    public final po6 b;

    public jl6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                po6Var.b[po6Var.a].e();
                po6Var.O1(true, true);
                return;
            default:
                po6Var.r0 = true;
                if (po6Var.a != 0) {
                    po6Var.a2(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
