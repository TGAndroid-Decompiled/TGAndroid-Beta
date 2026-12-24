package defpackage;
public final class j78 implements Runnable {
    public final byte a;
    public final k78 b;
    public final Throwable c;

    public j78(k78 k78Var, Throwable th, byte b) {
        this.a = b;
        this.b = k78Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.e = "failed: " + th.getMessage();
                return;
            default:
                k78Var.e = "benchmark failed: " + th.getMessage();
                return;
        }
    }
}
