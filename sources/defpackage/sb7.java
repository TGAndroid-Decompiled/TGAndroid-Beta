package defpackage;
public final class sb7 implements Runnable {
    public final byte a;
    public final tb7 b;

    public sb7(tb7 tb7Var, byte b) {
        this.a = b;
        this.b = tb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tb7 tb7Var = this.b;
        switch (b) {
            case 0:
                if (tb7Var.W != -1) {
                    sv7.f(tb7Var.Y.d0.x).j(tb7Var.W);
                    tb7Var.W = -1;
                    return;
                }
                return;
            case 1:
                tb7Var.Y.i();
                return;
            default:
                if (tb7Var.W != -1) {
                    sv7.f(tb7Var.Y.d0.x).j(tb7Var.W);
                    tb7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
