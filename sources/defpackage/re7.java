package defpackage;
public final class re7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final long c;
    public final Runnable d;

    public re7(ah7 ah7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ah7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
