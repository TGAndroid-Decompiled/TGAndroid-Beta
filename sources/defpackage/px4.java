package defpackage;
public final class px4 implements Runnable {
    public final byte a;
    public final sx4 b;

    public px4(sx4 sx4Var, byte b) {
        this.a = b;
        this.b = sx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sx4 sx4Var = this.b;
        switch (b) {
            case 0:
                sx4Var.dismiss();
                return;
            default:
                sx4Var.z0();
                return;
        }
    }
}
