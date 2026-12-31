package defpackage;
public final class dg2 implements mn6, eqa {
    public final byte a;
    public final eg2 b;

    public dg2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override
    public final boolean b(nn6 nn6Var, boolean z) {
        ig2 ig2Var = this.b.d;
        return ig2Var.p0(ig2Var.a.E(((Integer) nn6Var.getTag()).intValue()), !z, nn6Var);
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        boolean z = true;
        eg2 eg2Var = this.b;
        switch (b) {
            case 1:
                ig2 ig2Var = eg2Var.d;
                if (ig2Var.r != null) {
                    int i2 = ig2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    ig2Var.s1 = i;
                    if (z) {
                        cg2 I0 = ig2Var.I0();
                        ig2Var.N0();
                        ig2Var.L0(I0);
                    }
                    ig2Var.a.g(ig2Var.S0);
                    return;
                }
                return;
            default:
                eg2Var.d.v1 = i + 1;
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void c() {
    }
}
