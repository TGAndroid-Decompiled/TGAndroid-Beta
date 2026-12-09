package defpackage;
public final class pg7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final long c;
    public final Runnable d;

    public pg7(xi7 xi7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                xi7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
