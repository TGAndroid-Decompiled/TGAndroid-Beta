package defpackage;
public final class mb7 implements Runnable {
    public final byte a;
    public final nb7 b;

    public mb7(nb7 nb7Var, byte b) {
        this.a = b;
        this.b = nb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nb7 nb7Var = this.b;
        switch (b) {
            case 0:
                if (nb7Var.W != -1) {
                    yv7.f(nb7Var.Y.g0.x).j(nb7Var.W);
                    nb7Var.W = -1;
                    return;
                }
                return;
            case 1:
                nb7Var.Y.i();
                return;
            default:
                if (nb7Var.W != -1) {
                    yv7.f(nb7Var.Y.g0.x).j(nb7Var.W);
                    nb7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
