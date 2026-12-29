package defpackage;
public final class je2 implements Runnable {
    public final byte a;
    public final oe2 b;

    public je2(oe2 oe2Var, byte b) {
        this.a = b;
        this.b = oe2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oe2 oe2Var = this.b;
        switch (b) {
            case 0:
                ex7.f(oe2Var.C.a).k(168, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                oe2Var.E = false;
                oe2Var.d();
                ex7.f(oe2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                oe2Var.e();
                return;
        }
    }
}
