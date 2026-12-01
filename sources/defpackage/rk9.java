package defpackage;
public final class rk9 implements Runnable {
    public final byte a;
    public final wk9 b;

    public rk9(wk9 wk9Var, byte b) {
        this.a = b;
        this.b = wk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                vn9 vn9Var = wk9Var.M2;
                if (vn9Var != null && wk9Var.g2 != null) {
                    wk9Var.N2 = true;
                    vn9Var.b().a.n(false);
                    try {
                        wk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gm9) wk9Var.g2).a(wk9Var, wk9Var.M2, true);
                    return;
                }
                return;
            case 1:
                wk9Var.K();
                return;
            default:
                wk9Var.P();
                return;
        }
    }
}
