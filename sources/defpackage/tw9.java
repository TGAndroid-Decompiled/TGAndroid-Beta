package defpackage;
public final class tw9 implements Runnable {
    public final byte a;
    public final ax9 b;
    public final Runnable c;

    public tw9(ax9 ax9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ax9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        ax9 ax9Var = this.b;
        switch (b) {
            case 0:
                if (!ax9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!ax9Var.h) {
                    ax9Var.h = true;
                    ax9Var.e.C();
                    ax9Var.b.removeCallbacks(ax9Var.n);
                    t84 t84Var = ax9Var.f;
                    if (t84Var != null) {
                        t84Var.g1();
                        ax9Var.f = null;
                    }
                    ax9Var.g = null;
                    ax9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
