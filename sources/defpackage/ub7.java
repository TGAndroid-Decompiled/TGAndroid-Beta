package defpackage;
public final class ub7 implements Runnable {
    public final byte a;
    public final vb7 b;

    public ub7(vb7 vb7Var, byte b) {
        this.a = b;
        this.b = vb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vb7 vb7Var = this.b;
        switch (b) {
            case 0:
                if (vb7Var.W != -1) {
                    uv7.f(vb7Var.Y.d0.x).j(vb7Var.W);
                    vb7Var.W = -1;
                    return;
                }
                return;
            case 1:
                vb7Var.Y.i();
                return;
            default:
                if (vb7Var.W != -1) {
                    uv7.f(vb7Var.Y.d0.x).j(vb7Var.W);
                    vb7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
