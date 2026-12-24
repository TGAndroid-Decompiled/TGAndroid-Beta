package defpackage;
public final class gv1 implements Runnable {
    public final byte a;
    public final hv1 b;

    public gv1(hv1 hv1Var, byte b) {
        this.a = b;
        this.b = hv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hv1 hv1Var = this.b;
        switch (b) {
            case 0:
                lu1 lu1Var = hv1Var.L.e0;
                if (lu1Var != null) {
                    lu1Var.X0 = false;
                    q12 q12Var = lu1Var.Y0;
                    if (q12Var != null) {
                        q12Var.s(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                lu1 lu1Var2 = hv1Var.L.e0;
                if (lu1Var2 != null) {
                    lu1Var2.u1();
                    return;
                }
                return;
        }
    }
}
