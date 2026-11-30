package defpackage;
public final class fg2 implements pk6, lpa {
    public final byte a;
    public final gg2 b;

    public fg2(gg2 gg2Var, byte b) {
        this.a = b;
        this.b = gg2Var;
    }

    @Override
    public final boolean a(qk6 qk6Var, boolean z) {
        kg2 kg2Var = this.b.d;
        return kg2Var.g0(kg2Var.a.E(((Integer) qk6Var.getTag()).intValue()), !z, qk6Var);
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        boolean z = true;
        gg2 gg2Var = this.b;
        switch (b) {
            case 1:
                kg2 kg2Var = gg2Var.d;
                if (kg2Var.r != null) {
                    int i2 = kg2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    kg2Var.p1 = i;
                    if (z) {
                        eg2 z0 = kg2Var.z0();
                        kg2Var.E0();
                        kg2Var.C0(z0);
                    }
                    kg2Var.a.g(kg2Var.P0);
                    return;
                }
                return;
            default:
                gg2Var.d.s1 = i + 1;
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
