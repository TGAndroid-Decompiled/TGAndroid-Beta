package defpackage;
public final class ps1 implements Runnable {
    public final byte a;
    public final qs1 b;

    public ps1(qs1 qs1Var, byte b) {
        this.a = b;
        this.b = qs1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qs1 qs1Var = this.b;
        switch (b) {
            case 0:
                xr1 xr1Var = qs1Var.L.e0;
                if (xr1Var != null) {
                    xr1Var.X0 = false;
                    ny1 ny1Var = xr1Var.Y0;
                    if (ny1Var != null) {
                        ny1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                xr1 xr1Var2 = qs1Var.L.e0;
                if (xr1Var2 != null) {
                    xr1Var2.v1();
                    return;
                }
                return;
        }
    }
}
