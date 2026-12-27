package defpackage;
public final class lj4 implements Runnable {
    public final byte a;
    public final qj4 b;

    public lj4(qj4 qj4Var, byte b) {
        this.a = b;
        this.b = qj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj4 qj4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = qj4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = qj4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
