package defpackage;
public final class pz9 implements Runnable {
    public final byte a;
    public final wz9 b;
    public final Runnable c;

    public pz9(wz9 wz9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wz9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        wz9 wz9Var = this.b;
        switch (b) {
            case 0:
                if (!wz9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!wz9Var.h) {
                    wz9Var.h = true;
                    wz9Var.e.C();
                    wz9Var.b.removeCallbacks(wz9Var.n);
                    ea4 ea4Var = wz9Var.f;
                    if (ea4Var != null) {
                        ea4Var.h1();
                        wz9Var.f = null;
                    }
                    wz9Var.g = null;
                    wz9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
