package defpackage;
public final class n49 implements Runnable {
    public final byte a;
    public final t49 b;

    public n49(t49 t49Var, byte b) {
        this.a = b;
        this.b = t49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t49 t49Var = this.b;
        switch (b) {
            case 0:
                t49Var.h0 = true;
                return;
            case 1:
                t49Var.w();
                return;
            default:
                if (!t49Var.n0) {
                    e07 e07Var = t49Var.M;
                    e07Var.getClass();
                    e07Var.p(t49Var);
                    return;
                }
                return;
        }
    }
}
