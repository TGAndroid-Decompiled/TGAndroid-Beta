package defpackage;
public final class v97 implements Runnable {
    public final byte a;
    public final w97 b;

    public v97(w97 w97Var, byte b) {
        this.a = b;
        this.b = w97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                if (w97Var.W != -1) {
                    rt7.f(w97Var.Y.d0.x).j(w97Var.W);
                    w97Var.W = -1;
                    return;
                }
                return;
            case 1:
                w97Var.Y.i();
                return;
            default:
                if (w97Var.W != -1) {
                    rt7.f(w97Var.Y.d0.x).j(w97Var.W);
                    w97Var.W = -1;
                    return;
                }
                return;
        }
    }
}
