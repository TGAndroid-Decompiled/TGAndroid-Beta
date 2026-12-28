package defpackage;
public final class h29 implements Runnable {
    public final byte a;
    public final q29 b;

    public h29(q29 q29Var, byte b) {
        this.a = b;
        this.b = q29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q29 q29Var = this.b;
        switch (b) {
            case 0:
                q29Var.c();
                return;
            case 1:
                q29Var.d();
                return;
            case 2:
                q29Var.g(false);
                return;
            default:
                q29Var.e();
                return;
        }
    }
}
