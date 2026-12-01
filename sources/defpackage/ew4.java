package defpackage;
public final class ew4 implements Runnable {
    public final byte a;
    public final hw4 b;

    public ew4(hw4 hw4Var, byte b) {
        this.a = b;
        this.b = hw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hw4 hw4Var = this.b;
        switch (b) {
            case 0:
                hw4Var.dismiss();
                return;
            default:
                hw4Var.z0();
                return;
        }
    }
}
