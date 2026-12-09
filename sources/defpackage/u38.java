package defpackage;
public final class u38 implements bv3 {
    public final byte a;
    public final y48 b;
    public final boolean c;

    public u38(y48 y48Var, boolean z, byte b) {
        this.a = b;
        this.b = y48Var;
        this.c = z;
    }

    @Override
    public final void a(fya fyaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                h48 h48Var = y48Var.W0;
                if (fyaVar == y48Var.c1) {
                    y48Var.c1 = null;
                    if (!z2) {
                        h48Var.setVisibility(8);
                        ue8.e(y48Var.f1).g();
                        h48Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                q38 q38Var = y48Var.M0;
                if (fyaVar == y48Var.V0) {
                    y48Var.V0 = null;
                    if (!z2) {
                        q38Var.setVisibility(8);
                    }
                    q38Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
