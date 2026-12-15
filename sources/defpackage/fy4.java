package defpackage;
public final class fy4 implements Runnable {
    public final byte a;
    public final iy4 b;

    public fy4(iy4 iy4Var, byte b) {
        this.a = b;
        this.b = iy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iy4 iy4Var = this.b;
        switch (b) {
            case 0:
                iy4Var.dismiss();
                return;
            default:
                iy4Var.z0();
                return;
        }
    }
}
