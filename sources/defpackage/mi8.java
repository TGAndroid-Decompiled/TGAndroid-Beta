package defpackage;
public final class mi8 implements Runnable {
    public final byte a;
    public final oi8 b;

    public mi8(oi8 oi8Var, byte b) {
        this.a = b;
        this.b = oi8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oi8 oi8Var = this.b;
        switch (b) {
            case 0:
                oi8Var.d.a(false);
                return;
            default:
                Runnable runnable = oi8Var.I;
                oi8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = oi8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
