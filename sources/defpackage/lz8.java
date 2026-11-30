package defpackage;
public final class lz8 implements Runnable {
    public final byte a;
    public final rz8 b;

    public lz8(rz8 rz8Var, byte b) {
        this.a = b;
        this.b = rz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz8 rz8Var = this.b;
        switch (b) {
            case 0:
                rz8Var.e0 = true;
                return;
            case 1:
                rz8Var.u();
                return;
            default:
                if (!rz8Var.k0) {
                    dw6 dw6Var = rz8Var.J;
                    dw6Var.getClass();
                    dw6Var.h(rz8Var);
                    return;
                }
                return;
        }
    }
}
