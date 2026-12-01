package defpackage;
public final class o09 implements Runnable {
    public final byte a;
    public final u09 b;

    public o09(u09 u09Var, byte b) {
        this.a = b;
        this.b = u09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u09 u09Var = this.b;
        switch (b) {
            case 0:
                u09Var.e0 = true;
                return;
            case 1:
                u09Var.u();
                return;
            default:
                if (!u09Var.k0) {
                    bx6 bx6Var = u09Var.J;
                    bx6Var.getClass();
                    bx6Var.z(u09Var);
                    return;
                }
                return;
        }
    }
}
