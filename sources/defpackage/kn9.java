package defpackage;
public final class kn9 implements Runnable {
    public final byte a;
    public final pn9 b;

    public kn9(pn9 pn9Var, byte b) {
        this.a = b;
        this.b = pn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pn9 pn9Var = this.b;
        switch (b) {
            case 0:
                qq9 qq9Var = pn9Var.M2;
                if (qq9Var != null && pn9Var.g2 != null) {
                    pn9Var.N2 = true;
                    qq9Var.b().a.m(false);
                    try {
                        pn9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((ap9) pn9Var.g2).a(pn9Var, pn9Var.M2, true);
                    return;
                }
                return;
            case 1:
                pn9Var.L();
                return;
            default:
                pn9Var.Q();
                return;
        }
    }
}
