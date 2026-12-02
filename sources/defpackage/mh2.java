package defpackage;
public final class mh2 implements kn6, rsa {
    public final byte a;
    public final nh2 b;

    public mh2(nh2 nh2Var, byte b) {
        this.a = b;
        this.b = nh2Var;
    }

    @Override
    public final boolean a(ln6 ln6Var, boolean z) {
        rh2 rh2Var = this.b.d;
        return rh2Var.i0(rh2Var.a.E(((Integer) ln6Var.getTag()).intValue()), !z, ln6Var);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        nh2 nh2Var = this.b;
        switch (b) {
            case 1:
                rh2 rh2Var = nh2Var.d;
                if (rh2Var.r != null) {
                    int i2 = rh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    rh2Var.p1 = i;
                    if (z) {
                        lh2 A0 = rh2Var.A0();
                        rh2Var.F0();
                        rh2Var.D0(A0);
                    }
                    rh2Var.a.g(rh2Var.P0);
                    return;
                }
                return;
            default:
                nh2Var.d.s1 = i + 1;
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
