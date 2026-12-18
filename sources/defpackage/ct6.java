package defpackage;
public final class ct6 implements Runnable {
    public final byte a;
    public final gp3 b;

    public ct6(gp3 gp3Var, byte b) {
        this.a = b;
        this.b = gp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gp3 gp3Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new ct6(gp3Var, (byte) 1));
                return;
            default:
                gp3Var.a("CANCELLED");
                return;
        }
    }
}
