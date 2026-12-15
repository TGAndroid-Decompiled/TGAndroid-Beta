package defpackage;
public final class e59 implements Runnable {
    public final byte a;
    public final k59 b;

    public e59(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                k59Var.e0 = true;
                return;
            case 1:
                k59Var.x();
                return;
            default:
                if (!k59Var.k0) {
                    e07 e07Var = k59Var.J;
                    e07Var.getClass();
                    e07Var.c(k59Var);
                    return;
                }
                return;
        }
    }
}
