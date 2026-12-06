package defpackage;
public final class jf7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final long c;
    public final Runnable d;

    public jf7(qh7 qh7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                qh7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
