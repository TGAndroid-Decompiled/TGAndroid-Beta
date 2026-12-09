package defpackage;
public final class iz9 implements Runnable {
    public final byte a;
    public final pz9 b;
    public final Runnable c;

    public iz9(pz9 pz9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = pz9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        pz9 pz9Var = this.b;
        switch (b) {
            case 0:
                if (!pz9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!pz9Var.h) {
                    pz9Var.h = true;
                    pz9Var.e.C();
                    pz9Var.b.removeCallbacks(pz9Var.n);
                    b94 b94Var = pz9Var.f;
                    if (b94Var != null) {
                        b94Var.g1();
                        pz9Var.f = null;
                    }
                    pz9Var.g = null;
                    pz9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
