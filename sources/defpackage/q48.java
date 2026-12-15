package defpackage;
public final class q48 implements qv3 {
    public final byte a;
    public final s58 b;
    public final boolean c;

    public q48(s58 s58Var, boolean z, byte b) {
        this.a = b;
        this.b = s58Var;
        this.c = z;
    }

    @Override
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                c58 c58Var = s58Var.X0;
                if (nzaVar == s58Var.d1) {
                    s58Var.d1 = null;
                    if (!z2) {
                        c58Var.setVisibility(8);
                        rf8.e(s58Var.g1).g();
                        c58Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                m48 m48Var = s58Var.N0;
                if (nzaVar == s58Var.W0) {
                    s58Var.W0 = null;
                    if (!z2) {
                        m48Var.setVisibility(8);
                    }
                    m48Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
