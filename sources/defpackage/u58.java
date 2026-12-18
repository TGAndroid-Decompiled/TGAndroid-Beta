package defpackage;
public final class u58 implements Runnable {
    public final byte a;
    public final v58 b;
    public final Throwable c;

    public u58(v58 v58Var, Throwable th, byte b) {
        this.a = b;
        this.b = v58Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                v58Var.e = "failed: " + th.getMessage();
                return;
            default:
                v58Var.e = "benchmark failed: " + th.getMessage();
                return;
        }
    }
}
