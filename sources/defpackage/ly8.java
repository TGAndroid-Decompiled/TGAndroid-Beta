package defpackage;
public final class ly8 implements Runnable {
    public final byte a;
    public final ry8 b;

    public ly8(ry8 ry8Var, byte b) {
        this.a = b;
        this.b = ry8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ry8 ry8Var = this.b;
        switch (b) {
            case 0:
                ry8Var.e0 = true;
                return;
            case 1:
                ry8Var.r();
                return;
            default:
                if (!ry8Var.k0) {
                    uv6 uv6Var = ry8Var.J;
                    uv6Var.getClass();
                    uv6Var.r(ry8Var);
                    return;
                }
                return;
        }
    }
}
