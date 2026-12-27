package defpackage;
public final class qg2 implements Runnable {
    public final byte a;
    public final wg2 b;

    public qg2(wg2 wg2Var, byte b) {
        this.a = b;
        this.b = wg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wg2 wg2Var = this.b;
        switch (b) {
            case 0:
                e38.f(wg2Var.C.a).k(168, Long.valueOf(wg2Var.c), Long.valueOf(wg2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                wg2Var.E = false;
                wg2Var.d();
                e38.f(wg2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                wg2Var.e();
                return;
        }
    }
}
