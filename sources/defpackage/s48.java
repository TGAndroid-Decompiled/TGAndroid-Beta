package defpackage;
public final class s48 implements qv3 {
    public final byte a;
    public final u58 b;
    public final boolean c;

    public s48(u58 u58Var, boolean z, byte b) {
        this.a = b;
        this.b = u58Var;
        this.c = z;
    }

    @Override
    public final void a(pza pzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                e58 e58Var = u58Var.X0;
                if (pzaVar == u58Var.d1) {
                    u58Var.d1 = null;
                    if (!z2) {
                        e58Var.setVisibility(8);
                        tf8.e(u58Var.g1).g();
                        e58Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                o48 o48Var = u58Var.N0;
                if (pzaVar == u58Var.W0) {
                    u58Var.W0 = null;
                    if (!z2) {
                        o48Var.setVisibility(8);
                    }
                    o48Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
