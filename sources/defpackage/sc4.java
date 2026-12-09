package defpackage;
public final class sc4 implements Runnable {
    public final byte a;
    public final xc4 b;

    public sc4(xc4 xc4Var, byte b) {
        this.a = b;
        this.b = xc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc4 xc4Var = this.b;
        switch (b) {
            case 0:
                xc4Var.U = false;
                xc4Var.T = true;
                xc4Var.g();
                return;
            default:
                xc4Var.post(new sc4(xc4Var, (byte) 0));
                return;
        }
    }
}
