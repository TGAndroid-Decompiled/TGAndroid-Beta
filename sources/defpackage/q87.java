package defpackage;
public final class q87 implements Runnable {
    public final byte a;
    public final r87 b;

    public q87(r87 r87Var, byte b) {
        this.a = b;
        this.b = r87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                if (r87Var.W != -1) {
                    or7.f(r87Var.Y.d0.x).j(r87Var.W);
                    r87Var.W = -1;
                    return;
                }
                return;
            case 1:
                r87Var.Y.i();
                return;
            default:
                if (r87Var.W != -1) {
                    or7.f(r87Var.Y.d0.x).j(r87Var.W);
                    r87Var.W = -1;
                    return;
                }
                return;
        }
    }
}
