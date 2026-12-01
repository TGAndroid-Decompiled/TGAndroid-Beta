package defpackage;
public final class sk9 implements Runnable {
    public final byte a;
    public final xk9 b;

    public sk9(xk9 xk9Var, byte b) {
        this.a = b;
        this.b = xk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                wn9 wn9Var = xk9Var.M2;
                if (wn9Var != null && xk9Var.g2 != null) {
                    xk9Var.N2 = true;
                    wn9Var.b().a.n(false);
                    try {
                        xk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((hm9) xk9Var.g2).a(xk9Var, xk9Var.M2, true);
                    return;
                }
                return;
            case 1:
                xk9Var.K();
                return;
            default:
                xk9Var.P();
                return;
        }
    }
}
