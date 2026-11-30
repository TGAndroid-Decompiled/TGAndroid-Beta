package defpackage;
public final class hh8 implements Runnable {
    public final byte a;
    public final jh8 b;

    public hh8(jh8 jh8Var, byte b) {
        this.a = b;
        this.b = jh8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh8 jh8Var = this.b;
        switch (b) {
            case 0:
                jh8Var.d.a(false);
                return;
            default:
                Runnable runnable = jh8Var.I;
                jh8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = jh8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
