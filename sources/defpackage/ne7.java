package defpackage;
public final class ne7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final long c;
    public final Runnable d;

    public ne7(yg7 yg7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.d3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                yg7Var.d3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
