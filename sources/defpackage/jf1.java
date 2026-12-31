package defpackage;
public final class jf1 implements Runnable {
    public final byte a;
    public final lf1 b;

    public jf1(lf1 lf1Var, byte b) {
        this.a = b;
        this.b = lf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lf1 lf1Var = this.b;
        switch (b) {
            case 0:
                kf1 kf1Var = lf1Var.a;
                if (kf1Var != null) {
                    kf1Var.d.requestFocus();
                    pm.J3(lf1Var.a.d);
                    return;
                }
                return;
            default:
                lf1Var.e0();
                return;
        }
    }
}
