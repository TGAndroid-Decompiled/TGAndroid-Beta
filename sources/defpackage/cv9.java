package defpackage;
public final class cv9 implements Runnable {
    public final byte a;
    public final jv9 b;
    public final Runnable c;

    public cv9(jv9 jv9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jv9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        jv9 jv9Var = this.b;
        switch (b) {
            case 0:
                if (!jv9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!jv9Var.h) {
                    jv9Var.h = true;
                    jv9Var.e.C();
                    jv9Var.b.removeCallbacks(jv9Var.n);
                    d74 d74Var = jv9Var.f;
                    if (d74Var != null) {
                        d74Var.g1();
                        jv9Var.f = null;
                    }
                    jv9Var.g = null;
                    jv9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
