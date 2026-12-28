package defpackage;
public final class su9 implements Runnable {
    public final byte a;
    public final uu9 b;

    public su9(uu9 uu9Var, byte b) {
        this.a = b;
        this.b = uu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uu9 uu9Var = this.b;
        switch (b) {
            case 0:
                uu9Var.g(false);
                return;
            default:
                yv7.f(uu9Var.c).k(317, new Object[0]);
                return;
        }
    }
}
