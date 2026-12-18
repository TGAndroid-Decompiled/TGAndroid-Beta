package defpackage;
public final class kh7 implements Runnable {
    public final byte a;
    public final lh7 b;

    public kh7(lh7 lh7Var, byte b) {
        this.a = b;
        this.b = lh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lh7 lh7Var = this.b;
        switch (b) {
            case 0:
                if (lh7Var.W != -1) {
                    v18.f(lh7Var.Y.g0.x).j(lh7Var.W);
                    lh7Var.W = -1;
                    return;
                }
                return;
            case 1:
                lh7Var.Y.i();
                return;
            default:
                if (lh7Var.W != -1) {
                    v18.f(lh7Var.Y.g0.x).j(lh7Var.W);
                    lh7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
