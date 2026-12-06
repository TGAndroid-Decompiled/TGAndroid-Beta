package defpackage;
public final class ny9 implements Runnable {
    public final byte a;
    public final uy9 b;
    public final Runnable c;

    public ny9(uy9 uy9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = uy9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                if (!uy9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!uy9Var.h) {
                    uy9Var.h = true;
                    uy9Var.e.C();
                    uy9Var.b.removeCallbacks(uy9Var.n);
                    x84 x84Var = uy9Var.f;
                    if (x84Var != null) {
                        x84Var.g1();
                        uy9Var.f = null;
                    }
                    uy9Var.g = null;
                    uy9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
