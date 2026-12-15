package defpackage;
public final class ch7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final long c;
    public final Runnable d;

    public ch7(lj7 lj7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                lj7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
