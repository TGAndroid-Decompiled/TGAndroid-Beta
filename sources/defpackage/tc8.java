package defpackage;
public final class tc8 implements lz3 {
    public final byte a;
    public final xd8 b;
    public final boolean c;

    public tc8(xd8 xd8Var, boolean z, byte b) {
        this.a = b;
        this.b = xd8Var;
        this.c = z;
    }

    @Override
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                id8 id8Var = xd8Var.c1;
                if (g9bVar == xd8Var.i1) {
                    xd8Var.i1 = null;
                    if (!z2) {
                        id8Var.setVisibility(8);
                        vn8.e(xd8Var.l1).g();
                        id8Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                pc8 pc8Var = xd8Var.Q0;
                if (g9bVar == xd8Var.b1) {
                    xd8Var.b1 = null;
                    if (!z2) {
                        pc8Var.setVisibility(8);
                    }
                    pc8Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
