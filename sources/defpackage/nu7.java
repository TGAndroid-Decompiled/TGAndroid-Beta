package defpackage;
public final class nu7 implements Runnable {
    public final byte a;
    public final ru7 b;

    public nu7(ru7 ru7Var, byte b) {
        this.a = b;
        this.b = ru7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
                if (ru7Var.k2) {
                    ru7Var.k2 = false;
                    ru7Var.c2.setLoading(false);
                    ru7Var.b1();
                    return;
                }
                return;
            case 1:
                if (!ru7Var.i2) {
                    ru7Var.i2 = true;
                    ru7Var.h2 = false;
                    ru7Var.g2 = false;
                    ru7Var.dismiss();
                    Runnable runnable = ru7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!ru7Var.j2) {
                    ru7Var.j2 = true;
                    d85 d85Var = ru7Var.s2;
                    if (d85Var != null) {
                        d85Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ru7Var.a1();
                return;
            default:
                ru7Var.dismiss();
                return;
        }
    }
}
