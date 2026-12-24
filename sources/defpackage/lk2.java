package defpackage;
public final class lk2 implements xw6, k6b {
    public final byte a;
    public final mk2 b;

    public lk2(mk2 mk2Var, byte b) {
        this.a = b;
        this.b = mk2Var;
    }

    @Override
    public final boolean c(yw6 yw6Var, boolean z) {
        qk2 qk2Var = this.b.d;
        return qk2Var.p0(qk2Var.a.E(((Integer) yw6Var.getTag()).intValue()), !z, yw6Var);
    }

    @Override
    public final void j(int i) {
        byte b = this.a;
        boolean z = true;
        mk2 mk2Var = this.b;
        switch (b) {
            case 1:
                qk2 qk2Var = mk2Var.d;
                if (qk2Var.r != null) {
                    int i2 = qk2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    qk2Var.s1 = i;
                    if (z) {
                        kk2 I0 = qk2Var.I0();
                        qk2Var.N0();
                        qk2Var.L0(I0);
                    }
                    qk2Var.a.g(qk2Var.S0);
                    return;
                }
                return;
            default:
                mk2Var.d.v1 = i + 1;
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
