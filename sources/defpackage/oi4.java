package defpackage;
public final class oi4 implements Runnable {
    public final byte a;
    public final ti4 b;

    public oi4(ti4 ti4Var, byte b) {
        this.a = b;
        this.b = ti4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ti4 ti4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ti4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = ti4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
