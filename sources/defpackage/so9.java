package defpackage;
public final class so9 implements Runnable {
    public final byte a;
    public final yo9 b;

    public so9(yo9 yo9Var, byte b) {
        this.a = b;
        this.b = yo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yo9 yo9Var = this.b;
        switch (b) {
            case 0:
                xr9 xr9Var = yo9Var.M2;
                if (xr9Var != null && yo9Var.g2 != null) {
                    yo9Var.N2 = true;
                    xr9Var.b().a.n(false);
                    try {
                        yo9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((kq9) yo9Var.g2).a(yo9Var, yo9Var.M2, true);
                    return;
                }
                return;
            case 1:
                yo9Var.L();
                return;
            default:
                yo9Var.Q();
                return;
        }
    }
}
