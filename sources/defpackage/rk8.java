package defpackage;
public final class rk8 implements Runnable {
    public final byte a;
    public final tk8 b;

    public rk8(tk8 tk8Var, byte b) {
        this.a = b;
        this.b = tk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tk8 tk8Var = this.b;
        switch (b) {
            case 0:
                tk8Var.d.a(false);
                return;
            default:
                Runnable runnable = tk8Var.I;
                tk8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = tk8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
