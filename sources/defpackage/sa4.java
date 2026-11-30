package defpackage;
public final class sa4 implements Runnable {
    public final byte a;
    public final xa4 b;

    public sa4(xa4 xa4Var, byte b) {
        this.a = b;
        this.b = xa4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xa4 xa4Var = this.b;
        switch (b) {
            case 0:
                xa4Var.U = false;
                xa4Var.T = true;
                xa4Var.g();
                return;
            default:
                xa4Var.post(new sa4(xa4Var, (byte) 0));
                return;
        }
    }
}
