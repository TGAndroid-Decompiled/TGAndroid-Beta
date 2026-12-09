package defpackage;
public final class a29 implements Runnable {
    public final byte a;
    public final k29 b;

    public a29(k29 k29Var, byte b) {
        this.a = b;
        this.b = k29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                k29Var.c();
                return;
            case 1:
                k29Var.d();
                return;
            case 2:
                k29Var.g(false);
                return;
            default:
                k29Var.e();
                return;
        }
    }
}
