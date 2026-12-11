package defpackage;
public final class gy2 implements Runnable {
    public final byte a;
    public final vy2 b;

    public gy2(vy2 vy2Var, byte b) {
        this.a = b;
        this.b = vy2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy2 vy2Var = this.b;
        switch (b) {
            case 0:
                vy2Var.c0 = null;
                return;
            case 1:
                vy2Var.A.g0(null);
                a58 a58Var = vy2Var.C;
                if (a58Var != null) {
                    a58Var.a();
                    vy2Var.z.removeView(vy2Var.C);
                    vy2Var.C = null;
                    return;
                }
                return;
            default:
                vy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(r63.h).start();
                return;
        }
    }
}
