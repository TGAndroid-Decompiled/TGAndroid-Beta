package defpackage;
public final class ix2 implements Runnable {
    public final byte a;
    public final xx2 b;

    public ix2(xx2 xx2Var, byte b) {
        this.a = b;
        this.b = xx2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx2 xx2Var = this.b;
        switch (b) {
            case 0:
                xx2Var.c0 = null;
                return;
            case 1:
                xx2Var.A.g0(null);
                zz7 zz7Var = xx2Var.C;
                if (zz7Var != null) {
                    zz7Var.a();
                    xx2Var.z.removeView(xx2Var.C);
                    xx2Var.C = null;
                    return;
                }
                return;
            default:
                xx2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(r53.h).start();
                return;
        }
    }
}
