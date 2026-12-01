package defpackage;
public final class ew9 implements Runnable {
    public final byte a;
    public final lw9 b;
    public final Runnable c;

    public ew9(lw9 lw9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = lw9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        lw9 lw9Var = this.b;
        switch (b) {
            case 0:
                if (!lw9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!lw9Var.h) {
                    lw9Var.h = true;
                    lw9Var.e.C();
                    lw9Var.b.removeCallbacks(lw9Var.n);
                    z74 z74Var = lw9Var.f;
                    if (z74Var != null) {
                        z74Var.g1();
                        lw9Var.f = null;
                    }
                    lw9Var.g = null;
                    lw9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
