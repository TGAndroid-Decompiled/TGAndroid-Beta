package defpackage;
public final class e78 implements Runnable {
    public final byte a;
    public final f78 b;
    public final Throwable c;

    public e78(f78 f78Var, Throwable th, byte b) {
        this.a = b;
        this.b = f78Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        f78 f78Var = this.b;
        switch (b) {
            case 0:
                f78Var.e = "failed: " + th.getMessage();
                return;
            default:
                f78Var.e = "benchmark failed: " + th.getMessage();
                return;
        }
    }
}
