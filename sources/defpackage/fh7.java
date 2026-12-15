package defpackage;
public final class fh7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final long c;
    public final Runnable d;

    public fh7(oj7 oj7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                oj7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
