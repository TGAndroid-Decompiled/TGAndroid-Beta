package defpackage;
public final class c92 implements Runnable {
    public final byte a;
    public final hw3 b;

    public c92(hw3 hw3Var, byte b) {
        this.a = b;
        this.b = hw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hw3 hw3Var = this.b;
        switch (b) {
            case 0:
                gw3 gw3Var = hw3Var.d;
                gw3Var.requestFocus();
                ul.G3(gw3Var);
                return;
            default:
                ul.v1(hw3Var.d);
                return;
        }
    }
}
