package defpackage;
public final class ex4 implements Runnable {
    public final byte a;
    public final fx4 b;

    public ex4(fx4 fx4Var, byte b) {
        this.a = b;
        this.b = fx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fx4 fx4Var = this.b;
        switch (b) {
            case 0:
                if (fx4Var.d.K == fx4Var) {
                    fx4Var.d.a0 = false;
                    fx4Var.d.b0 = null;
                    fx4Var.d.h();
                    return;
                }
                return;
            default:
                if (fx4Var.d.K == fx4Var && !fx4Var.b) {
                    fx4Var.d.a0 = true;
                    Runnable runnable = fx4Var.d.b0;
                    fx4Var.d.b0 = null;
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
