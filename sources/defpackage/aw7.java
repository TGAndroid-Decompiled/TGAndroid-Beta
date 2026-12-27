package defpackage;
public final class aw7 implements Runnable {
    public final byte a;
    public final gw7 b;

    public aw7(gw7 gw7Var, byte b) {
        this.a = b;
        this.b = gw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw7 gw7Var = this.b;
        switch (b) {
            case 0:
                gw7Var.dismiss();
                return;
            case 1:
                gw7Var.X0(true, false);
                return;
            default:
                gw7Var.X0(true, false);
                return;
        }
    }
}
