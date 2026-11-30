package defpackage;
public final class tt9 implements Runnable {
    public final byte a;
    public final au9 b;
    public final Runnable c;

    public tt9(au9 au9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = au9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        au9 au9Var = this.b;
        switch (b) {
            case 0:
                if (!au9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!au9Var.h) {
                    au9Var.h = true;
                    au9Var.e.C();
                    au9Var.b.removeCallbacks(au9Var.n);
                    b74 b74Var = au9Var.f;
                    if (b74Var != null) {
                        b74Var.g1();
                        au9Var.f = null;
                    }
                    au9Var.g = null;
                    au9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
