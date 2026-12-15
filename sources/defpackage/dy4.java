package defpackage;
public final class dy4 implements Runnable {
    public final byte a;
    public final gy4 b;

    public dy4(gy4 gy4Var, byte b) {
        this.a = b;
        this.b = gy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gy4 gy4Var = this.b;
        switch (b) {
            case 0:
                gy4Var.dismiss();
                return;
            default:
                gy4Var.z0();
                return;
        }
    }
}
