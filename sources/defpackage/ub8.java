package defpackage;
public final class ub8 implements jz3 {
    public final byte a;
    public final xc8 b;
    public final boolean c;

    public ub8(xc8 xc8Var, boolean z, byte b) {
        this.a = b;
        this.b = xc8Var;
        this.c = z;
    }

    @Override
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                ic8 ic8Var = xc8Var.c1;
                if (h8bVar == xc8Var.i1) {
                    xc8Var.i1 = null;
                    if (!z2) {
                        ic8Var.setVisibility(8);
                        vm8.e(xc8Var.l1).g();
                        ic8Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                qb8 qb8Var = xc8Var.Q0;
                if (h8bVar == xc8Var.b1) {
                    xc8Var.b1 = null;
                    if (!z2) {
                        qb8Var.setVisibility(8);
                    }
                    qb8Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
