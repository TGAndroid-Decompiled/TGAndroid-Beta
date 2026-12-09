package defpackage;
public final class jy2 implements Runnable {
    public final byte a;
    public final yy2 b;

    public jy2(yy2 yy2Var, byte b) {
        this.a = b;
        this.b = yy2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yy2 yy2Var = this.b;
        switch (b) {
            case 0:
                yy2Var.c0 = null;
                return;
            case 1:
                yy2Var.A.g0(null);
                l58 l58Var = yy2Var.C;
                if (l58Var != null) {
                    l58Var.a();
                    yy2Var.z.removeView(yy2Var.C);
                    yy2Var.C = null;
                    return;
                }
                return;
            default:
                yy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(t63.h).start();
                return;
        }
    }
}
