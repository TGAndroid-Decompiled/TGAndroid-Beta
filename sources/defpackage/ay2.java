package defpackage;
public final class ay2 implements Runnable {
    public final byte a;
    public final py2 b;

    public ay2(py2 py2Var, byte b) {
        this.a = b;
        this.b = py2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py2 py2Var = this.b;
        switch (b) {
            case 0:
                py2Var.c0 = null;
                return;
            case 1:
                py2Var.A.g0(null);
                p28 p28Var = py2Var.C;
                if (p28Var != null) {
                    p28Var.a();
                    py2Var.z.removeView(py2Var.C);
                    py2Var.C = null;
                    return;
                }
                return;
            default:
                py2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(k63.h).start();
                return;
        }
    }
}
