package defpackage;
public final class ob4 implements Runnable {
    public final byte a;
    public final tb4 b;

    public ob4(tb4 tb4Var, byte b) {
        this.a = b;
        this.b = tb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tb4 tb4Var = this.b;
        switch (b) {
            case 0:
                tb4Var.U = false;
                tb4Var.T = true;
                tb4Var.g();
                return;
            default:
                tb4Var.post(new ob4(tb4Var, (byte) 0));
                return;
        }
    }
}
