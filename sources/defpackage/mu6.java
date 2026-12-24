package defpackage;
public final class mu6 implements Runnable {
    public final byte a;
    public final lq3 b;

    public mu6(lq3 lq3Var, byte b) {
        this.a = b;
        this.b = lq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lq3 lq3Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new mu6(lq3Var, (byte) 1));
                return;
            default:
                lq3Var.a("CANCELLED");
                return;
        }
    }
}
