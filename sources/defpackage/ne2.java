package defpackage;
public final class ne2 implements Runnable {
    public final byte a;
    public final te2 b;

    public ne2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                ru7.f(te2Var.C.a).k(168, Long.valueOf(te2Var.c), Long.valueOf(te2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                te2Var.E = false;
                te2Var.d();
                ru7.f(te2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                te2Var.e();
                return;
        }
    }
}
