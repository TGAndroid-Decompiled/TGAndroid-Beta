package defpackage;
public final class fe2 implements Runnable {
    public final byte a;
    public final le2 b;

    public fe2(le2 le2Var, byte b) {
        this.a = b;
        this.b = le2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        le2 le2Var = this.b;
        switch (b) {
            case 0:
                ds7.f(le2Var.C.a).k(166, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                le2Var.E = false;
                le2Var.d();
                ds7.f(le2Var.C.a).k(172, new Object[0]);
                return;
            case 2:
            default:
                le2Var.e();
                return;
        }
    }
}
