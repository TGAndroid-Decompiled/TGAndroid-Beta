package defpackage;
public final class vf2 implements Runnable {
    public final byte a;
    public final bg2 b;

    public vf2(bg2 bg2Var, byte b) {
        this.a = b;
        this.b = bg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bg2 bg2Var = this.b;
        switch (b) {
            case 0:
                v18.f(bg2Var.C.a).k(168, Long.valueOf(bg2Var.c), Long.valueOf(bg2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                bg2Var.E = false;
                bg2Var.d();
                v18.f(bg2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                bg2Var.e();
                return;
        }
    }
}
