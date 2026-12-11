package defpackage;
public final class cg7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final long c;
    public final Runnable d;

    public cg7(li7 li7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                li7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
