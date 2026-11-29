package defpackage;
public final class ch2 implements kl6, tpa {
    public final byte a;
    public final dh2 b;

    public ch2(dh2 dh2Var, byte b) {
        this.a = b;
        this.b = dh2Var;
    }

    @Override
    public final boolean a(ll6 ll6Var, boolean z) {
        hh2 hh2Var = this.b.d;
        return hh2Var.i0(hh2Var.a.E(((Integer) ll6Var.getTag()).intValue()), !z, ll6Var);
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        boolean z = true;
        dh2 dh2Var = this.b;
        switch (b) {
            case 1:
                hh2 hh2Var = dh2Var.d;
                if (hh2Var.r != null) {
                    int i2 = hh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    hh2Var.p1 = i;
                    if (z) {
                        bh2 A0 = hh2Var.A0();
                        hh2Var.F0();
                        hh2Var.D0(A0);
                    }
                    hh2Var.a.g(hh2Var.P0);
                    return;
                }
                return;
            default:
                dh2Var.d.s1 = i + 1;
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
