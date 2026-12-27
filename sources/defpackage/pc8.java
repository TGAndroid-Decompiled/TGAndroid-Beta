package defpackage;
public final class pc8 implements fz3 {
    public final byte a;
    public final sd8 b;
    public final boolean c;

    public pc8(sd8 sd8Var, boolean z, byte b) {
        this.a = b;
        this.b = sd8Var;
        this.c = z;
    }

    @Override
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                dd8 dd8Var = sd8Var.c1;
                if (z8bVar == sd8Var.i1) {
                    sd8Var.i1 = null;
                    if (!z2) {
                        dd8Var.setVisibility(8);
                        rn8.e(sd8Var.l1).g();
                        dd8Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                lc8 lc8Var = sd8Var.Q0;
                if (z8bVar == sd8Var.b1) {
                    sd8Var.b1 = null;
                    if (!z2) {
                        lc8Var.setVisibility(8);
                    }
                    lc8Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
