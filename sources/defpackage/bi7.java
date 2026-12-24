package defpackage;
public final class bi7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final long c;
    public final Runnable d;

    public bi7(pk7 pk7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.g3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                pk7Var.g3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
