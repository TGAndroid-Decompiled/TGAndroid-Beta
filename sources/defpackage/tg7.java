package defpackage;
public final class tg7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final long c;
    public final Runnable d;

    public tg7(gj7 gj7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.j3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                gj7Var.j3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
