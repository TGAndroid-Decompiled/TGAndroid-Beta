package defpackage;
public final class dh7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final long c;
    public final Runnable d;

    public dh7(mj7 mj7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                mj7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
