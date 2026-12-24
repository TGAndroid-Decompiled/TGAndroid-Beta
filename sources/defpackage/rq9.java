package defpackage;
public final class rq9 implements Runnable {
    public final byte a;
    public final wq9 b;

    public rq9(wq9 wq9Var, byte b) {
        this.a = b;
        this.b = wq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wq9 wq9Var = this.b;
        switch (b) {
            case 0:
                vt9 vt9Var = wq9Var.M2;
                if (vt9Var != null && wq9Var.g2 != null) {
                    wq9Var.N2 = true;
                    vt9Var.b().a.m(false);
                    try {
                        wq9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((is9) wq9Var.g2).a(wq9Var, wq9Var.M2, true);
                    return;
                }
                return;
            case 1:
                wq9Var.L();
                return;
            default:
                wq9Var.Q();
                return;
        }
    }
}
