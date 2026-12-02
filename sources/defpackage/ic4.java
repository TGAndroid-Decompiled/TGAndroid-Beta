package defpackage;
public final class ic4 implements Runnable {
    public final byte a;
    public final nc4 b;

    public ic4(nc4 nc4Var, byte b) {
        this.a = b;
        this.b = nc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nc4 nc4Var = this.b;
        switch (b) {
            case 0:
                nc4Var.U = false;
                nc4Var.T = true;
                nc4Var.g();
                return;
            default:
                nc4Var.post(new ic4(nc4Var, (byte) 0));
                return;
        }
    }
}
