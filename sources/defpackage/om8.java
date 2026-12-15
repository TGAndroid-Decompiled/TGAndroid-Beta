package defpackage;
public final class om8 implements Runnable {
    public final byte a;
    public final qm8 b;

    public om8(qm8 qm8Var, byte b) {
        this.a = b;
        this.b = qm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qm8 qm8Var = this.b;
        switch (b) {
            case 0:
                qm8Var.d.a(false);
                return;
            default:
                Runnable runnable = qm8Var.I;
                qm8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = qm8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
