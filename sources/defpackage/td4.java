package defpackage;
public final class td4 implements Runnable {
    public final byte a;
    public final yd4 b;

    public td4(yd4 yd4Var, byte b) {
        this.a = b;
        this.b = yd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd4 yd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = yd4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = yd4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
