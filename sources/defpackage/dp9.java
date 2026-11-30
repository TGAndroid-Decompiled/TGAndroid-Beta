package defpackage;
public final class dp9 implements Runnable {
    public final byte a;
    public final gp9 b;

    public dp9(gp9 gp9Var, byte b) {
        this.a = b;
        this.b = gp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gp9 gp9Var = this.b;
        switch (b) {
            case 0:
                gp9Var.g(false);
                return;
            default:
                ep7.f(gp9Var.c).k(311, new Object[0]);
                return;
        }
    }
}
