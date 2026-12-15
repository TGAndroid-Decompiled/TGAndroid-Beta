package defpackage;
public final class vo9 implements Runnable {
    public final byte a;
    public final bp9 b;

    public vo9(bp9 bp9Var, byte b) {
        this.a = b;
        this.b = bp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp9 bp9Var = this.b;
        switch (b) {
            case 0:
                as9 as9Var = bp9Var.M2;
                if (as9Var != null && bp9Var.g2 != null) {
                    bp9Var.N2 = true;
                    as9Var.b().a.n(false);
                    try {
                        bp9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((nq9) bp9Var.g2).a(bp9Var, bp9Var.M2, true);
                    return;
                }
                return;
            case 1:
                bp9Var.L();
                return;
            default:
                bp9Var.Q();
                return;
        }
    }
}
