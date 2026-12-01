package defpackage;
public final class gx2 implements Runnable {
    public final byte a;
    public final vx2 b;

    public gx2(vx2 vx2Var, byte b) {
        this.a = b;
        this.b = vx2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vx2 vx2Var = this.b;
        switch (b) {
            case 0:
                vx2Var.c0 = null;
                return;
            case 1:
                vx2Var.A.g0(null);
                v18 v18Var = vx2Var.C;
                if (v18Var != null) {
                    v18Var.a();
                    vx2Var.z.removeView(vx2Var.C);
                    vx2Var.C = null;
                    return;
                }
                return;
            default:
                vx2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(q53.h).start();
                return;
        }
    }
}
