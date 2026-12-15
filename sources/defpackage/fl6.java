package defpackage;
public final class fl6 implements vd {
    public final byte a;
    public final lo6 b;

    public fl6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                lo6Var.b[lo6Var.a].d();
                lo6Var.z1(true, true);
                return;
            default:
                lo6Var.o0 = true;
                if (lo6Var.a != 0) {
                    lo6Var.L1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
