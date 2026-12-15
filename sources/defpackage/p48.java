package defpackage;
public final class p48 implements pv3 {
    public final byte a;
    public final r58 b;
    public final boolean c;

    public p48(r58 r58Var, boolean z, byte b) {
        this.a = b;
        this.b = r58Var;
        this.c = z;
    }

    @Override
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                b58 b58Var = r58Var.X0;
                if (mzaVar == r58Var.d1) {
                    r58Var.d1 = null;
                    if (!z2) {
                        b58Var.setVisibility(8);
                        qf8.e(r58Var.g1).g();
                        b58Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                l48 l48Var = r58Var.N0;
                if (mzaVar == r58Var.W0) {
                    r58Var.W0 = null;
                    if (!z2) {
                        l48Var.setVisibility(8);
                    }
                    l48Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
