package defpackage;
public final class l09 implements Runnable {
    public final byte a;
    public final r09 b;

    public l09(r09 r09Var, byte b) {
        this.a = b;
        this.b = r09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r09 r09Var = this.b;
        switch (b) {
            case 0:
                r09Var.e0 = true;
                return;
            case 1:
                r09Var.u();
                return;
            default:
                if (!r09Var.k0) {
                    ax6 ax6Var = r09Var.J;
                    ax6Var.getClass();
                    ax6Var.z(r09Var);
                    return;
                }
                return;
        }
    }
}
