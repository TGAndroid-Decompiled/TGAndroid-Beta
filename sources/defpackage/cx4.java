package defpackage;
public final class cx4 implements Runnable {
    public final byte a;
    public final dx4 b;

    public cx4(dx4 dx4Var, byte b) {
        this.a = b;
        this.b = dx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dx4 dx4Var = this.b;
        switch (b) {
            case 0:
                if (dx4Var.d.K == dx4Var) {
                    dx4Var.d.a0 = false;
                    dx4Var.d.b0 = null;
                    dx4Var.d.h();
                    return;
                }
                return;
            default:
                if (dx4Var.d.K == dx4Var && !dx4Var.b) {
                    dx4Var.d.a0 = true;
                    Runnable runnable = dx4Var.d.b0;
                    dx4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
