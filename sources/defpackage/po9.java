package defpackage;
public final class po9 implements Runnable {
    public final byte a;
    public final vo9 b;

    public po9(vo9 vo9Var, byte b) {
        this.a = b;
        this.b = vo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                ur9 ur9Var = vo9Var.M2;
                if (ur9Var != null && vo9Var.g2 != null) {
                    vo9Var.N2 = true;
                    ur9Var.b().a.n(false);
                    try {
                        vo9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gq9) vo9Var.g2).a(vo9Var, vo9Var.M2, true);
                    return;
                }
                return;
            case 1:
                vo9Var.L();
                return;
            default:
                vo9Var.Q();
                return;
        }
    }
}
