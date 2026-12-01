package defpackage;
public final class dw4 implements Runnable {
    public final byte a;
    public final gw4 b;

    public dw4(gw4 gw4Var, byte b) {
        this.a = b;
        this.b = gw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw4 gw4Var = this.b;
        switch (b) {
            case 0:
                gw4Var.dismiss();
                return;
            default:
                gw4Var.z0();
                return;
        }
    }
}
