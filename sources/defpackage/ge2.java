package defpackage;
public final class ge2 implements Runnable {
    public final byte a;
    public final me2 b;

    public ge2(me2 me2Var, byte b) {
        this.a = b;
        this.b = me2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        me2 me2Var = this.b;
        switch (b) {
            case 0:
                es7.f(me2Var.C.a).k(166, Long.valueOf(me2Var.c), Long.valueOf(me2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                me2Var.E = false;
                me2Var.d();
                es7.f(me2Var.C.a).k(172, new Object[0]);
                return;
            case 2:
            default:
                me2Var.e();
                return;
        }
    }
}
