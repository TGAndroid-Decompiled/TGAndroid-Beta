package defpackage;
public final class uc7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final long c;
    public final Runnable d;

    public uc7(ef7 ef7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ef7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
