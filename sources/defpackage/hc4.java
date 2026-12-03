package defpackage;
public final class hc4 implements Runnable {
    public final byte a;
    public final mc4 b;

    public hc4(mc4 mc4Var, byte b) {
        this.a = b;
        this.b = mc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc4 mc4Var = this.b;
        switch (b) {
            case 0:
                mc4Var.U = false;
                mc4Var.T = true;
                mc4Var.g();
                return;
            default:
                mc4Var.post(new hc4(mc4Var, (byte) 0));
                return;
        }
    }
}
