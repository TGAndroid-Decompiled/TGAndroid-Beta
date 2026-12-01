package defpackage;
public final class fk6 implements Runnable {
    public final byte a;
    public final dl3 b;

    public fk6(dl3 dl3Var, byte b) {
        this.a = b;
        this.b = dl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new fk6(dl3Var, (byte) 1));
                return;
            default:
                dl3Var.a("CANCELLED");
                return;
        }
    }
}
