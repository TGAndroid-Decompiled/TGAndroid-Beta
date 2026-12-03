package defpackage;
public final class bj8 implements Runnable {
    public final byte a;
    public final dj8 b;

    public bj8(dj8 dj8Var, byte b) {
        this.a = b;
        this.b = dj8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dj8 dj8Var = this.b;
        switch (b) {
            case 0:
                dj8Var.d.a(false);
                return;
            default:
                Runnable runnable = dj8Var.I;
                dj8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = dj8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
