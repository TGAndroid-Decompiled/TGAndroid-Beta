package defpackage;
public final class kd9 implements Runnable {
    public final byte a;
    public final qd9 b;

    public kd9(qd9 qd9Var, byte b) {
        this.a = b;
        this.b = qd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd9 qd9Var = this.b;
        switch (b) {
            case 0:
                qd9Var.h0 = true;
                return;
            case 1:
                qd9Var.w();
                return;
            default:
                if (!qd9Var.n0) {
                    b77 b77Var = qd9Var.M;
                    b77Var.getClass();
                    b77Var.b0(qd9Var);
                    return;
                }
                return;
        }
    }
}
