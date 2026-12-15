package defpackage;
public final class ei2 implements eq6, pwa {
    public final byte a;
    public final fi2 b;

    public ei2(fi2 fi2Var, byte b) {
        this.a = b;
        this.b = fi2Var;
    }

    @Override
    public final boolean d(fq6 fq6Var, boolean z) {
        ji2 ji2Var = this.b.d;
        return ji2Var.j0(ji2Var.a.E(((Integer) fq6Var.getTag()).intValue()), !z, fq6Var);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        fi2 fi2Var = this.b;
        switch (b) {
            case 1:
                ji2 ji2Var = fi2Var.d;
                if (ji2Var.r != null) {
                    int i2 = ji2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    ji2Var.p1 = i;
                    if (z) {
                        di2 B0 = ji2Var.B0();
                        ji2Var.G0();
                        ji2Var.E0(B0);
                    }
                    ji2Var.a.g(ji2Var.P0);
                    return;
                }
                return;
            default:
                fi2Var.d.s1 = i + 1;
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
