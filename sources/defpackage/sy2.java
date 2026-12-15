package defpackage;
public final class sy2 implements Runnable {
    public final byte a;
    public final iz2 b;

    public sy2(iz2 iz2Var, byte b) {
        this.a = b;
        this.b = iz2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iz2 iz2Var = this.b;
        switch (b) {
            case 0:
                iz2Var.c0 = null;
                return;
            case 1:
                iz2Var.A.g0(null);
                h68 h68Var = iz2Var.C;
                if (h68Var != null) {
                    h68Var.a();
                    iz2Var.z.removeView(iz2Var.C);
                    iz2Var.C = null;
                    return;
                }
                return;
            default:
                iz2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(f73.h).start();
                return;
        }
    }
}
