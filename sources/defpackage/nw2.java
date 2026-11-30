package defpackage;
public final class nw2 implements Runnable {
    public final byte a;
    public final cx2 b;

    public nw2(cx2 cx2Var, byte b) {
        this.a = b;
        this.b = cx2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cx2 cx2Var = this.b;
        switch (b) {
            case 0:
                cx2Var.c0 = null;
                return;
            case 1:
                cx2Var.A.g0(null);
                u08 u08Var = cx2Var.C;
                if (u08Var != null) {
                    u08Var.a();
                    cx2Var.z.removeView(cx2Var.C);
                    cx2Var.C = null;
                    return;
                }
                return;
            default:
                cx2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(v43.h).start();
                return;
        }
    }
}
