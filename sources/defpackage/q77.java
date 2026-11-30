package defpackage;
public final class q77 implements Runnable {
    public final byte a;
    public final r77 b;

    public q77(r77 r77Var, byte b) {
        this.a = b;
        this.b = r77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r77 r77Var = this.b;
        switch (b) {
            case 0:
                if (r77Var.W != -1) {
                    lq7.f(r77Var.Y.d0.x).j(r77Var.W);
                    r77Var.W = -1;
                    return;
                }
                return;
            case 1:
                r77Var.Y.i();
                return;
            default:
                if (r77Var.W != -1) {
                    lq7.f(r77Var.Y.d0.x).j(r77Var.W);
                    r77Var.W = -1;
                    return;
                }
                return;
        }
    }
}
