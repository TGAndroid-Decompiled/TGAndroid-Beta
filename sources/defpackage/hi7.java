package defpackage;
public final class hi7 implements Runnable {
    public final byte a;
    public final ii7 b;

    public hi7(ii7 ii7Var, byte b) {
        this.a = b;
        this.b = ii7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ii7 ii7Var = this.b;
        switch (b) {
            case 0:
                if (ii7Var.W != -1) {
                    v28.f(ii7Var.Y.g0.x).j(ii7Var.W);
                    ii7Var.W = -1;
                    return;
                }
                return;
            case 1:
                ii7Var.Y.i();
                return;
            default:
                if (ii7Var.W != -1) {
                    v28.f(ii7Var.Y.g0.x).j(ii7Var.W);
                    ii7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
