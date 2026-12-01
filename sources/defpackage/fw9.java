package defpackage;
public final class fw9 implements Runnable {
    public final byte a;
    public final mw9 b;
    public final Runnable c;

    public fw9(mw9 mw9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = mw9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                if (!mw9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!mw9Var.h) {
                    mw9Var.h = true;
                    mw9Var.e.C();
                    mw9Var.b.removeCallbacks(mw9Var.n);
                    y74 y74Var = mw9Var.f;
                    if (y74Var != null) {
                        y74Var.g1();
                        mw9Var.f = null;
                    }
                    mw9Var.g = null;
                    mw9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
