package defpackage;
public final class um7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final long c;
    public final Runnable d;

    public um7(ep7 ep7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ep7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
