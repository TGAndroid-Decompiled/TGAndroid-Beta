package defpackage;
public final class lj6 implements Runnable {
    public final byte a;
    public final mj6 b;
    public final qj6 c;

    public lj6(mj6 mj6Var, qj6 qj6Var, byte b) {
        this.a = b;
        this.b = mj6Var;
        this.c = qj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj6 qj6Var = this.c;
        mj6 mj6Var = this.b;
        switch (b) {
            case 0:
                mj6Var.l(qj6Var, false);
                return;
            default:
                mj6Var.l(qj6Var, false);
                return;
        }
    }
}
