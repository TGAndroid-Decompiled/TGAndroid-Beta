package defpackage;
public final class vd2 implements Runnable {
    public final byte a;
    public final be2 b;

    public vd2(be2 be2Var, byte b) {
        this.a = b;
        this.b = be2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        be2 be2Var = this.b;
        switch (b) {
            case 0:
                op7.f(be2Var.C.a).k(166, Long.valueOf(be2Var.c), Long.valueOf(be2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                be2Var.E = false;
                be2Var.d();
                op7.f(be2Var.C.a).k(172, new Object[0]);
                return;
            case 2:
            default:
                be2Var.e();
                return;
        }
    }
}
