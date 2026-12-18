package defpackage;
public final class hj2 implements nv6, n4b {
    public final byte a;
    public final ij2 b;

    public hj2(ij2 ij2Var, byte b) {
        this.a = b;
        this.b = ij2Var;
    }

    @Override
    public final boolean c(ov6 ov6Var, boolean z) {
        mj2 mj2Var = this.b.d;
        return mj2Var.p0(mj2Var.a.E(((Integer) ov6Var.getTag()).intValue()), !z, ov6Var);
    }

    @Override
    public final void n(int i) {
        byte b = this.a;
        boolean z = true;
        ij2 ij2Var = this.b;
        switch (b) {
            case 1:
                mj2 mj2Var = ij2Var.d;
                if (mj2Var.r != null) {
                    int i2 = mj2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    mj2Var.s1 = i;
                    if (z) {
                        gj2 I0 = mj2Var.I0();
                        mj2Var.N0();
                        mj2Var.L0(I0);
                    }
                    mj2Var.a.g(mj2Var.S0);
                    return;
                }
                return;
            default:
                ij2Var.d.v1 = i + 1;
                return;
        }
    }

    @Override
    public final void q() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
