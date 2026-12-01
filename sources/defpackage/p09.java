package defpackage;
public final class p09 implements Runnable {
    public final byte a;
    public final v09 b;

    public p09(v09 v09Var, byte b) {
        this.a = b;
        this.b = v09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v09 v09Var = this.b;
        switch (b) {
            case 0:
                v09Var.e0 = true;
                return;
            case 1:
                v09Var.u();
                return;
            default:
                if (!v09Var.k0) {
                    ax6 ax6Var = v09Var.J;
                    ax6Var.getClass();
                    ax6Var.z(v09Var);
                    return;
                }
                return;
        }
    }
}
