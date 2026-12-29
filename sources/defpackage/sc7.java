package defpackage;
public final class sc7 implements Runnable {
    public final byte a;
    public final tc7 b;

    public sc7(tc7 tc7Var, byte b) {
        this.a = b;
        this.b = tc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc7 tc7Var = this.b;
        switch (b) {
            case 0:
                if (tc7Var.W != -1) {
                    ex7.f(tc7Var.Y.g0.x).j(tc7Var.W);
                    tc7Var.W = -1;
                    return;
                }
                return;
            case 1:
                tc7Var.Y.i();
                return;
            default:
                if (tc7Var.W != -1) {
                    ex7.f(tc7Var.Y.g0.x).j(tc7Var.W);
                    tc7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
