package defpackage;
public final class kt9 implements Runnable {
    public final byte a;
    public final nt9 b;

    public kt9(nt9 nt9Var, byte b) {
        this.a = b;
        this.b = nt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt9 nt9Var = this.b;
        switch (b) {
            case 0:
                nt9Var.g(false);
                return;
            default:
                rt7.f(nt9Var.c).k(313, new Object[0]);
                return;
        }
    }
}
