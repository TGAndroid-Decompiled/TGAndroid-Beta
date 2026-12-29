package defpackage;
public final class ay2 implements Runnable {
    public final byte a;
    public final oy2 b;

    public ay2(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.c0 = null;
                return;
            case 1:
                oy2Var.A.e0(null);
                d88 d88Var = oy2Var.C;
                if (d88Var != null) {
                    d88Var.a();
                    oy2Var.z.removeView(oy2Var.C);
                    oy2Var.C = null;
                    return;
                }
                return;
            default:
                oy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(i63.h).start();
                return;
        }
    }
}
