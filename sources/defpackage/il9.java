package defpackage;
public final class il9 implements Runnable {
    public final byte a;
    public final nl9 b;

    public il9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                mo9 mo9Var = nl9Var.M2;
                if (mo9Var != null && nl9Var.g2 != null) {
                    nl9Var.N2 = true;
                    mo9Var.b().a.m(false);
                    try {
                        nl9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((xm9) nl9Var.g2).a(nl9Var, nl9Var.M2, true);
                    return;
                }
                return;
            case 1:
                nl9Var.L();
                return;
            default:
                nl9Var.Q();
                return;
        }
    }
}
