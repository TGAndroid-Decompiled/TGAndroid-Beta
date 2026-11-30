package defpackage;
public final class hj6 implements Runnable {
    public final byte a;
    public final lk3 b;

    public hj6(lk3 lk3Var, byte b) {
        this.a = b;
        this.b = lk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lk3 lk3Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new hj6(lk3Var, (byte) 1));
                return;
            default:
                lk3Var.a("CANCELLED");
                return;
        }
    }
}
