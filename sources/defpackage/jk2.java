package defpackage;
public final class jk2 implements vw6, l5b {
    public final byte a;
    public final kk2 b;

    public jk2(kk2 kk2Var, byte b) {
        this.a = b;
        this.b = kk2Var;
    }

    @Override
    public final boolean c(ww6 ww6Var, boolean z) {
        ok2 ok2Var = this.b.d;
        return ok2Var.p0(ok2Var.a.E(((Integer) ww6Var.getTag()).intValue()), !z, ww6Var);
    }

    @Override
    public final void j(int i) {
        byte b = this.a;
        boolean z = true;
        kk2 kk2Var = this.b;
        switch (b) {
            case 1:
                ok2 ok2Var = kk2Var.d;
                if (ok2Var.r != null) {
                    int i2 = ok2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    ok2Var.s1 = i;
                    if (z) {
                        ik2 I0 = ok2Var.I0();
                        ok2Var.N0();
                        ok2Var.L0(I0);
                    }
                    ok2Var.a.g(ok2Var.S0);
                    return;
                }
                return;
            default:
                kk2Var.d.v1 = i + 1;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
