package defpackage;
public final class oc4 implements Runnable {
    public final byte a;
    public final tc4 b;

    public oc4(tc4 tc4Var, byte b) {
        this.a = b;
        this.b = tc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc4 tc4Var = this.b;
        switch (b) {
            case 0:
                tc4Var.U = false;
                tc4Var.T = true;
                tc4Var.g();
                return;
            default:
                tc4Var.post(new oc4(tc4Var, (byte) 0));
                return;
        }
    }
}
