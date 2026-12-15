package defpackage;
public final class sm8 implements Runnable {
    public final byte a;
    public final um8 b;

    public sm8(um8 um8Var, byte b) {
        this.a = b;
        this.b = um8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        um8 um8Var = this.b;
        switch (b) {
            case 0:
                um8Var.d.a(false);
                return;
            default:
                Runnable runnable = um8Var.I;
                um8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = um8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
