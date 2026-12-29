package defpackage;
public final class ao8 implements Runnable {
    public final byte a;
    public final co8 b;

    public ao8(co8 co8Var, byte b) {
        this.a = b;
        this.b = co8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        co8 co8Var = this.b;
        switch (b) {
            case 0:
                co8Var.d.a(false);
                return;
            default:
                Runnable runnable = co8Var.L;
                co8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = co8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
