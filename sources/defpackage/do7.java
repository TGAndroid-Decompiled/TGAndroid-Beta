package defpackage;
public final class do7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final long c;
    public final Runnable d;

    public do7(pq7 pq7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.i3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                pq7Var.i3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
