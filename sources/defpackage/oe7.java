package defpackage;
public final class oe7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final long c;
    public final Runnable d;

    public oe7(zg7 zg7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.d3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                zg7Var.d3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
