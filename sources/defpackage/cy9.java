package defpackage;
public final class cy9 implements Runnable {
    public final byte a;
    public final jy9 b;
    public final Runnable c;

    public cy9(jy9 jy9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jy9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        jy9 jy9Var = this.b;
        switch (b) {
            case 0:
                if (!jy9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!jy9Var.h) {
                    jy9Var.h = true;
                    jy9Var.e.C();
                    jy9Var.b.removeCallbacks(jy9Var.n);
                    t84 t84Var = jy9Var.f;
                    if (t84Var != null) {
                        t84Var.g1();
                        jy9Var.f = null;
                    }
                    jy9Var.g = null;
                    jy9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
