package defpackage;
public final class im8 implements Runnable {
    public final byte a;
    public final km8 b;

    public im8(km8 km8Var, byte b) {
        this.a = b;
        this.b = km8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        km8 km8Var = this.b;
        switch (b) {
            case 0:
                km8Var.d.a(false);
                return;
            default:
                Runnable runnable = km8Var.L;
                km8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = km8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
