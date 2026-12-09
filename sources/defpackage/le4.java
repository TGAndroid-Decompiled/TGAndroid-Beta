package defpackage;
public final class le4 implements Runnable {
    public final byte a;
    public final qe4 b;

    public le4(qe4 qe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = qe4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = qe4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
