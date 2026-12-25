package defpackage;
public final class oc9 implements Runnable {
    public final byte a;
    public final uc9 b;

    public oc9(uc9 uc9Var, byte b) {
        this.a = b;
        this.b = uc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uc9 uc9Var = this.b;
        switch (b) {
            case 0:
                uc9Var.h0 = true;
                return;
            case 1:
                uc9Var.x();
                return;
            default:
                if (!uc9Var.n0) {
                    t67 t67Var = uc9Var.M;
                    t67Var.getClass();
                    t67Var.R(uc9Var);
                    return;
                }
                return;
        }
    }
}
