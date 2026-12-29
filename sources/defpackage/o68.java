package defpackage;
public final class o68 implements fw3 {
    public final byte a;
    public final q78 b;
    public final boolean c;

    public o68(q78 q78Var, boolean z, byte b) {
        this.a = b;
        this.b = q78Var;
        this.c = z;
    }

    @Override
    public final void a(sza szaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                b78 b78Var = q78Var.c1;
                if (szaVar == q78Var.i1) {
                    q78Var.i1 = null;
                    if (!z2) {
                        b78Var.setVisibility(8);
                        fh8.e(q78Var.l1).g();
                        b78Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                k68 k68Var = q78Var.Q0;
                if (szaVar == q78Var.b1) {
                    q78Var.b1 = null;
                    if (!z2) {
                        k68Var.setVisibility(8);
                    }
                    k68Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
