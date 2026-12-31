package defpackage;
public final class qp7 implements Runnable {
    public final byte a;
    public final rq7 b;
    public final int c;

    public qp7(rq7 rq7Var, int i, byte b) {
        this.a = b;
        this.b = rq7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        mq7 mq7Var;
        byte b = this.a;
        int i = this.c;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.e2(i);
                return;
            case 1:
                if (!rq7Var.h && (mq7Var = rq7Var.b[i].h) != null) {
                    mq7Var.post(new qp7(rq7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                rq7Var.H1(i);
                return;
            case 3:
                rq7Var.J1(i);
                rq7Var.H1(i);
                rq7Var.e2(i);
                return;
            default:
                rq7Var.J1(i);
                rq7Var.H1(i);
                rq7Var.m2();
                rq7Var.j2(i, false);
                return;
        }
    }
}
