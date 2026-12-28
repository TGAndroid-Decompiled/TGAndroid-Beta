package defpackage;
public final class v48 implements ew3 {
    public final byte a;
    public final y58 b;
    public final boolean c;

    public v48(y58 y58Var, boolean z, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = z;
    }

    @Override
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                j58 j58Var = y58Var.c1;
                if (xxaVar == y58Var.i1) {
                    y58Var.i1 = null;
                    if (!z2) {
                        j58Var.setVisibility(8);
                        nf8.e(y58Var.l1).g();
                        j58Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                r48 r48Var = y58Var.Q0;
                if (xxaVar == y58Var.b1) {
                    y58Var.b1 = null;
                    if (!z2) {
                        r48Var.setVisibility(8);
                    }
                    r48Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
