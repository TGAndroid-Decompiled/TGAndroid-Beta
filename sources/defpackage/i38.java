package defpackage;
public final class i38 implements zu3 {
    public final byte a;
    public final m48 b;
    public final boolean c;

    public i38(m48 m48Var, boolean z, byte b) {
        this.a = b;
        this.b = m48Var;
        this.c = z;
    }

    @Override
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                v38 v38Var = m48Var.W0;
                if (zxaVar == m48Var.c1) {
                    m48Var.c1 = null;
                    if (!z2) {
                        v38Var.setVisibility(8);
                        le8.e(m48Var.f1).g();
                        v38Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                e38 e38Var = m48Var.M0;
                if (zxaVar == m48Var.V0) {
                    m48Var.V0 = null;
                    if (!z2) {
                        e38Var.setVisibility(8);
                    }
                    e38Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
