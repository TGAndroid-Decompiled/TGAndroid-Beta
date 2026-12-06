package defpackage;
public final class vt9 implements Runnable {
    public final byte a;
    public final xt9 b;

    public vt9(xt9 xt9Var, byte b) {
        this.a = b;
        this.b = xt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xt9 xt9Var = this.b;
        switch (b) {
            case 0:
                xt9Var.g(false);
                return;
            default:
                yt7.f(xt9Var.c).k(313, new Object[0]);
                return;
        }
    }
}
