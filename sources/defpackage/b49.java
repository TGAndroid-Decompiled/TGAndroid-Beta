package defpackage;
public final class b49 implements Runnable {
    public final byte a;
    public final g49 b;

    public b49(g49 g49Var, byte b) {
        this.a = b;
        this.b = g49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g49 g49Var = this.b;
        switch (b) {
            case 0:
                if (g49Var.h == null && g49Var.d != null && !g49Var.isFinished && g49Var.getParentActivity() != null) {
                    g49Var.f0(g49Var.d.H0(), 0.0f, true);
                    g49Var.h.setVisibility(4);
                    vz3 vz3Var = g49Var.y;
                    if (vz3Var != null) {
                        vz3Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vz3 vz3Var2 = g49Var.y;
                if (vz3Var2 != null) {
                    vz3Var2.invalidate();
                }
                g49Var.m0();
                return;
            default:
                g49Var.k0();
                return;
        }
    }
}
