package defpackage;
public final class hq9 implements Runnable {
    public final byte a;
    public final nq9 b;

    public hq9(nq9 nq9Var, byte b) {
        this.a = b;
        this.b = nq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nq9 nq9Var = this.b;
        switch (b) {
            case 0:
                mq9 mq9Var = nq9Var.a;
                if (mq9Var != null) {
                    mq9Var.E();
                    return;
                }
                return;
            case 1:
                nq9Var.c.a(nq9Var.r);
                lq9 lq9Var = nq9Var.d;
                lq9Var.getClass();
                lq9Var.postRunnable(new kq9(lq9Var, (byte) 1));
                nq9Var.d = null;
                return;
            default:
                nq9Var.c.q(nq9Var.y);
                return;
        }
    }
}
