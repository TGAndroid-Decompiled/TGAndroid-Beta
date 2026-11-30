package defpackage;
public final class sb7 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final long c;
    public final Runnable d;

    public sb7(ce7 ce7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ce7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
