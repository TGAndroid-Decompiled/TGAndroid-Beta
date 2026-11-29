package defpackage;
public final class du9 implements Runnable {
    public final byte a;
    public final ku9 b;
    public final Runnable c;

    public du9(ku9 ku9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ku9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        ku9 ku9Var = this.b;
        switch (b) {
            case 0:
                if (!ku9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!ku9Var.h) {
                    ku9Var.h = true;
                    ku9Var.e.C();
                    ku9Var.b.removeCallbacks(ku9Var.n);
                    v74 v74Var = ku9Var.f;
                    if (v74Var != null) {
                        v74Var.g1();
                        ku9Var.f = null;
                    }
                    ku9Var.g = null;
                    ku9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
