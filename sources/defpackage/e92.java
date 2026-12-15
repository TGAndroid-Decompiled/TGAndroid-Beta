package defpackage;
public final class e92 implements Runnable {
    public final byte a;
    public final xw3 b;

    public e92(xw3 xw3Var, byte b) {
        this.a = b;
        this.b = xw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xw3 xw3Var = this.b;
        switch (b) {
            case 0:
                ww3 ww3Var = xw3Var.d;
                ww3Var.requestFocus();
                bm.H3(ww3Var);
                return;
            default:
                bm.w1(xw3Var.d);
                return;
        }
    }
}
