package defpackage;
public final class oc7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final long c;
    public final Runnable d;

    public oc7(ye7 ye7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.f3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ye7Var.f3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
