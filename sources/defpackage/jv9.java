package defpackage;
public final class jv9 implements Runnable {
    public final byte a;
    public final qv9 b;
    public final Runnable c;

    public jv9(qv9 qv9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = qv9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                if (!qv9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!qv9Var.h) {
                    qv9Var.h = true;
                    qv9Var.e.C();
                    qv9Var.b.removeCallbacks(qv9Var.n);
                    e84 e84Var = qv9Var.f;
                    if (e84Var != null) {
                        e84Var.h1();
                        qv9Var.f = null;
                    }
                    qv9Var.g = null;
                    qv9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
