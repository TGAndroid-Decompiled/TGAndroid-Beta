package defpackage;
public final class nx4 implements Runnable {
    public final byte a;
    public final qx4 b;

    public nx4(qx4 qx4Var, byte b) {
        this.a = b;
        this.b = qx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qx4 qx4Var = this.b;
        switch (b) {
            case 0:
                qx4Var.dismiss();
                return;
            default:
                qx4Var.z0();
                return;
        }
    }
}
