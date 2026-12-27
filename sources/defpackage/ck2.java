package defpackage;
public final class ck2 implements rw6, d6b {
    public final byte a;
    public final dk2 b;

    public ck2(dk2 dk2Var, byte b) {
        this.a = b;
        this.b = dk2Var;
    }

    @Override
    public final boolean c(sw6 sw6Var, boolean z) {
        hk2 hk2Var = this.b.d;
        return hk2Var.q0(hk2Var.a.E(((Integer) sw6Var.getTag()).intValue()), !z, sw6Var);
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        boolean z = true;
        dk2 dk2Var = this.b;
        switch (b) {
            case 1:
                hk2 hk2Var = dk2Var.d;
                if (hk2Var.r != null) {
                    int i2 = hk2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    hk2Var.s1 = i;
                    if (z) {
                        bk2 I0 = hk2Var.I0();
                        hk2Var.N0();
                        hk2Var.L0(I0);
                    }
                    hk2Var.a.g(hk2Var.S0);
                    return;
                }
                return;
            default:
                dk2Var.d.v1 = i + 1;
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
