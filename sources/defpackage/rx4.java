package defpackage;
public final class rx4 implements Runnable {
    public final byte a;
    public final ux4 b;

    public rx4(ux4 ux4Var, byte b) {
        this.a = b;
        this.b = ux4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ux4 ux4Var = this.b;
        switch (b) {
            case 0:
                ux4Var.dismiss();
                return;
            default:
                ux4Var.z0();
                return;
        }
    }
}
