package defpackage;
public final class e92 implements Runnable {
    public final byte a;
    public final zw3 b;

    public e92(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                yw3 yw3Var = zw3Var.d;
                yw3Var.requestFocus();
                bm.H3(yw3Var);
                return;
            default:
                bm.w1(zw3Var.d);
                return;
        }
    }
}
