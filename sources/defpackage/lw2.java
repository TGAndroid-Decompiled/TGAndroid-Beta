package defpackage;
public final class lw2 implements Runnable {
    public final byte a;
    public final zw2 b;

    public lw2(zw2 zw2Var, byte b) {
        this.a = b;
        this.b = zw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zw2 zw2Var = this.b;
        switch (b) {
            case 0:
                zw2Var.c0 = null;
                return;
            case 1:
                zw2Var.A.e0(null);
                t38 t38Var = zw2Var.C;
                if (t38Var != null) {
                    t38Var.a();
                    zw2Var.z.removeView(zw2Var.C);
                    zw2Var.C = null;
                    return;
                }
                return;
            default:
                zw2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(t43.h).start();
                return;
        }
    }
}
