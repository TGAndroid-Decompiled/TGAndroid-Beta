package defpackage;
public final class ij9 implements Runnable {
    public final byte a;
    public final oj9 b;

    public ij9(oj9 oj9Var, byte b) {
        this.a = b;
        this.b = oj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oj9 oj9Var = this.b;
        switch (b) {
            case 0:
                nj9 nj9Var = oj9Var.a;
                if (nj9Var != null) {
                    nj9Var.u();
                    return;
                }
                return;
            case 1:
                oj9Var.c.a(oj9Var.r);
                mj9 mj9Var = oj9Var.d;
                mj9Var.getClass();
                mj9Var.postRunnable(new lj9(mj9Var, (byte) 1));
                oj9Var.d = null;
                return;
            default:
                oj9Var.c.q(oj9Var.y);
                return;
        }
    }
}
