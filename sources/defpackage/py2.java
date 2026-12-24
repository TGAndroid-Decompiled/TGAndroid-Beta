package defpackage;
public final class py2 implements Runnable {
    public final byte a;
    public final fz2 b;

    public py2(fz2 fz2Var, byte b) {
        this.a = b;
        this.b = fz2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fz2 fz2Var = this.b;
        switch (b) {
            case 0:
                fz2Var.c0 = null;
                return;
            case 1:
                fz2Var.A.e0(null);
                y78 y78Var = fz2Var.C;
                if (y78Var != null) {
                    y78Var.a();
                    fz2Var.z.removeView(fz2Var.C);
                    fz2Var.C = null;
                    return;
                }
                return;
            default:
                fz2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(a73.h).start();
                return;
        }
    }
}
