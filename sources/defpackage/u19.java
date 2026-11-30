package defpackage;
public final class u19 implements Runnable {
    public final byte a;
    public final z19 b;

    public u19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                if (z19Var.h == null && z19Var.d != null && !z19Var.isFinished && z19Var.getParentActivity() != null) {
                    z19Var.e0(z19Var.d.H0(), 0.0f, true);
                    z19Var.h.setVisibility(4);
                    wy3 wy3Var = z19Var.y;
                    if (wy3Var != null) {
                        wy3Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wy3 wy3Var2 = z19Var.y;
                if (wy3Var2 != null) {
                    wy3Var2.invalidate();
                }
                z19Var.l0();
                return;
            default:
                z19Var.j0();
                return;
        }
    }
}
