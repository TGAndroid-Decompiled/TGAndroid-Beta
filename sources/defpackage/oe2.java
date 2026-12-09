package defpackage;
public final class oe2 implements Runnable {
    public final byte a;
    public final ue2 b;

    public oe2(ue2 ue2Var, byte b) {
        this.a = b;
        this.b = ue2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ue2 ue2Var = this.b;
        switch (b) {
            case 0:
                dv7.f(ue2Var.C.a).k(168, Long.valueOf(ue2Var.c), Long.valueOf(ue2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                ue2Var.E = false;
                ue2Var.d();
                dv7.f(ue2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                ue2Var.e();
                return;
        }
    }
}
