package defpackage;
public final class e28 implements pu3 {
    public final byte a;
    public final g38 b;
    public final boolean c;

    public e28(g38 g38Var, boolean z, byte b) {
        this.a = b;
        this.b = g38Var;
        this.c = z;
    }

    @Override
    public final void a(ata ataVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                r28 r28Var = g38Var.c1;
                if (ataVar == g38Var.i1) {
                    g38Var.i1 = null;
                    if (!z2) {
                        r28Var.setVisibility(8);
                        jc8.e(g38Var.l1).g();
                        r28Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                a28 a28Var = g38Var.Q0;
                if (ataVar == g38Var.b1) {
                    g38Var.b1 = null;
                    if (!z2) {
                        a28Var.setVisibility(8);
                    }
                    a28Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
