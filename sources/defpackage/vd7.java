package defpackage;
public final class vd7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final long c;
    public final Runnable d;

    public vd7(fg7 fg7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                fg7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
