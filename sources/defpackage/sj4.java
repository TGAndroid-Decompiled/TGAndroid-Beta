package defpackage;
public final class sj4 implements Runnable {
    public final byte a;
    public final xj4 b;

    public sj4(xj4 xj4Var, byte b) {
        this.a = b;
        this.b = xj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xj4 xj4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = xj4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = xj4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
