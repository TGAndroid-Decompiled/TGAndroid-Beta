package defpackage;
public final class hx4 implements Runnable {
    public final byte a;
    public final kx4 b;

    public hx4(kx4 kx4Var, byte b) {
        this.a = b;
        this.b = kx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kx4 kx4Var = this.b;
        switch (b) {
            case 0:
                kx4Var.dismiss();
                return;
            default:
                kx4Var.z0();
                return;
        }
    }
}
