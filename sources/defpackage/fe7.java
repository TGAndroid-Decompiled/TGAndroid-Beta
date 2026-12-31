package defpackage;
public final class fe7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final long c;
    public final Runnable d;

    public fe7(gg7 gg7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.h3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                gg7Var.h3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
