package defpackage;
public final class qc4 implements Runnable {
    public final byte a;
    public final vc4 b;

    public qc4(vc4 vc4Var, byte b) {
        this.a = b;
        this.b = vc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vc4 vc4Var = this.b;
        switch (b) {
            case 0:
                vc4Var.U = false;
                vc4Var.T = true;
                vc4Var.g();
                return;
            default:
                vc4Var.post(new qc4(vc4Var, (byte) 0));
                return;
        }
    }
}
