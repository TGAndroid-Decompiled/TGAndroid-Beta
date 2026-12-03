package defpackage;
public final class uw9 implements Runnable {
    public final byte a;
    public final bx9 b;
    public final Runnable c;

    public uw9(bx9 bx9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = bx9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        bx9 bx9Var = this.b;
        switch (b) {
            case 0:
                if (!bx9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!bx9Var.h) {
                    bx9Var.h = true;
                    bx9Var.e.C();
                    bx9Var.b.removeCallbacks(bx9Var.n);
                    u84 u84Var = bx9Var.f;
                    if (u84Var != null) {
                        u84Var.g1();
                        bx9Var.f = null;
                    }
                    bx9Var.g = null;
                    bx9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
