package defpackage;
public final class cj8 implements Runnable {
    public final byte a;
    public final ej8 b;

    public cj8(ej8 ej8Var, byte b) {
        this.a = b;
        this.b = ej8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ej8 ej8Var = this.b;
        switch (b) {
            case 0:
                ej8Var.d.a(false);
                return;
            default:
                Runnable runnable = ej8Var.I;
                ej8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ej8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
