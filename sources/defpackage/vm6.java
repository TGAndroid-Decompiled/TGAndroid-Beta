package defpackage;
public final class vm6 implements Runnable {
    public final byte a;
    public final gm3 b;

    public vm6(gm3 gm3Var, byte b) {
        this.a = b;
        this.b = gm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gm3 gm3Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new vm6(gm3Var, (byte) 1));
                return;
            default:
                gm3Var.a("CANCELLED");
                return;
        }
    }
}
