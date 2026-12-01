package defpackage;
public final class sd2 implements Runnable {
    public final byte a;
    public final yd2 b;

    public sd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                kr7.f(yd2Var.C.a).k(166, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                yd2Var.E = false;
                yd2Var.d();
                kr7.f(yd2Var.C.a).k(172, new Object[0]);
                return;
            case 2:
            default:
                yd2Var.e();
                return;
        }
    }
}
