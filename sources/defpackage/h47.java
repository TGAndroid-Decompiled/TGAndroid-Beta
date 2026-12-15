package defpackage;
public final class h47 implements Runnable {
    public final byte a;
    public final x47 b;

    public h47(x47 x47Var, byte b) {
        this.a = b;
        this.b = x47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                x47Var.m0(new h47(x47Var, (byte) 1));
                return;
            default:
                x47Var.p0();
                return;
        }
    }
}
