package defpackage;
public final class ko8 implements Runnable {
    public final byte a;
    public final mo8 b;

    public ko8(mo8 mo8Var, byte b) {
        this.a = b;
        this.b = mo8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mo8Var.d.a(false);
                return;
            default:
                Runnable runnable = mo8Var.I;
                mo8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = mo8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
