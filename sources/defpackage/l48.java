package defpackage;
public final class l48 implements nv3 {
    public final byte a;
    public final o58 b;
    public final boolean c;

    public l48(o58 o58Var, boolean z, byte b) {
        this.a = b;
        this.b = o58Var;
        this.c = z;
    }

    @Override
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                y48 y48Var = o58Var.X0;
                if (jzaVar == o58Var.d1) {
                    o58Var.d1 = null;
                    if (!z2) {
                        y48Var.setVisibility(8);
                        nf8.e(o58Var.g1).g();
                        y48Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                h48 h48Var = o58Var.N0;
                if (jzaVar == o58Var.W0) {
                    o58Var.W0 = null;
                    if (!z2) {
                        h48Var.setVisibility(8);
                    }
                    h48Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
