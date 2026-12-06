package defpackage;
public final class ke2 implements Runnable {
    public final byte a;
    public final qe2 b;

    public ke2(qe2 qe2Var, byte b) {
        this.a = b;
        this.b = qe2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qe2 qe2Var = this.b;
        switch (b) {
            case 0:
                yt7.f(qe2Var.C.a).k(168, Long.valueOf(qe2Var.c), Long.valueOf(qe2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                qe2Var.E = false;
                qe2Var.d();
                yt7.f(qe2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                qe2Var.e();
                return;
        }
    }
}
