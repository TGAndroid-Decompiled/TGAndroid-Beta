package defpackage;
public final class n29 implements Runnable {
    public final byte a;
    public final t29 b;

    public n29(t29 t29Var, byte b) {
        this.a = b;
        this.b = t29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t29 t29Var = this.b;
        switch (b) {
            case 0:
                t29Var.e0 = true;
                return;
            case 1:
                t29Var.u();
                return;
            default:
                if (!t29Var.k0) {
                    fy6 fy6Var = t29Var.J;
                    fy6Var.getClass();
                    fy6Var.g(t29Var);
                    return;
                }
                return;
        }
    }
}
