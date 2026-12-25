package defpackage;
public final class pn7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final long c;
    public final Runnable d;

    public pn7(cq7 cq7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.j3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                cq7Var.j3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
