package defpackage;
public final class bw9 implements Runnable {
    public final byte a;
    public final iw9 b;
    public final Runnable c;

    public bw9(iw9 iw9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = iw9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        iw9 iw9Var = this.b;
        switch (b) {
            case 0:
                if (!iw9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!iw9Var.h) {
                    iw9Var.h = true;
                    iw9Var.e.C();
                    iw9Var.b.removeCallbacks(iw9Var.n);
                    y74 y74Var = iw9Var.f;
                    if (y74Var != null) {
                        y74Var.g1();
                        iw9Var.f = null;
                    }
                    iw9Var.g = null;
                    iw9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
