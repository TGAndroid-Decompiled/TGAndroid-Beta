package defpackage;
public final class iy4 implements Runnable {
    public final byte a;
    public final ly4 b;

    public iy4(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                ly4Var.dismiss();
                return;
            default:
                ly4Var.z0();
                return;
        }
    }
}
