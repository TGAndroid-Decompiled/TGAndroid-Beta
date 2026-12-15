package defpackage;
public final class te2 implements Runnable {
    public final byte a;
    public final ze2 b;

    public te2(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze2 ze2Var = this.b;
        switch (b) {
            case 0:
                rv7.f(ze2Var.C.a).k(168, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                ze2Var.E = false;
                ze2Var.d();
                rv7.f(ze2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                ze2Var.e();
                return;
        }
    }
}
