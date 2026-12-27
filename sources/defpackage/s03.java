package defpackage;
public final class s03 implements Runnable {
    public final byte a;
    public final h13 b;

    public s03(h13 h13Var, byte b) {
        this.a = b;
        this.b = h13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h13 h13Var = this.b;
        switch (b) {
            case 0:
                h13Var.c0 = null;
                return;
            case 1:
                h13Var.A.f0(null);
                fe8 fe8Var = h13Var.C;
                if (fe8Var != null) {
                    fe8Var.a();
                    h13Var.z.removeView(h13Var.C);
                    h13Var.C = null;
                    return;
                }
                return;
            default:
                h13Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(d93.h).start();
                return;
        }
    }
}
