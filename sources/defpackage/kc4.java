package defpackage;
public final class kc4 implements Runnable {
    public final byte a;
    public final pc4 b;

    public kc4(pc4 pc4Var, byte b) {
        this.a = b;
        this.b = pc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc4 pc4Var = this.b;
        switch (b) {
            case 0:
                pc4Var.U = false;
                pc4Var.T = true;
                pc4Var.g();
                return;
            default:
                pc4Var.post(new kc4(pc4Var, (byte) 0));
                return;
        }
    }
}
