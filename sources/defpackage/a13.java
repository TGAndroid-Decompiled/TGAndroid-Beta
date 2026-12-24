package defpackage;
public final class a13 implements Runnable {
    public final byte a;
    public final p13 b;

    public a13(p13 p13Var, byte b) {
        this.a = b;
        this.b = p13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p13 p13Var = this.b;
        switch (b) {
            case 0:
                p13Var.c0 = null;
                return;
            case 1:
                p13Var.A.f0(null);
                ke8 ke8Var = p13Var.C;
                if (ke8Var != null) {
                    ke8Var.a();
                    p13Var.z.removeView(p13Var.C);
                    p13Var.C = null;
                    return;
                }
                return;
            default:
                p13Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(m93.h).start();
                return;
        }
    }
}
