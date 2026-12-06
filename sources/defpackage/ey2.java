package defpackage;
public final class ey2 implements Runnable {
    public final byte a;
    public final ty2 b;

    public ey2(ty2 ty2Var, byte b) {
        this.a = b;
        this.b = ty2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty2 ty2Var = this.b;
        switch (b) {
            case 0:
                ty2Var.c0 = null;
                return;
            case 1:
                ty2Var.A.g0(null);
                d48 d48Var = ty2Var.C;
                if (d48Var != null) {
                    d48Var.a();
                    ty2Var.z.removeView(ty2Var.C);
                    ty2Var.C = null;
                    return;
                }
                return;
            default:
                ty2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(n63.h).start();
                return;
        }
    }
}
