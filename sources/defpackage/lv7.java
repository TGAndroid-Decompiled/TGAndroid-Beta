package defpackage;
public final class lv7 implements Runnable {
    public final byte a;
    public final pv7 b;

    public lv7(pv7 pv7Var, byte b) {
        this.a = b;
        this.b = pv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pv7 pv7Var = this.b;
        switch (b) {
            case 0:
                if (pv7Var.k2) {
                    pv7Var.k2 = false;
                    pv7Var.c2.setLoading(false);
                    pv7Var.b1();
                    return;
                }
                return;
            case 1:
                if (!pv7Var.i2) {
                    pv7Var.i2 = true;
                    pv7Var.h2 = false;
                    pv7Var.g2 = false;
                    pv7Var.dismiss();
                    Runnable runnable = pv7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!pv7Var.j2) {
                    pv7Var.j2 = true;
                    m85 m85Var = pv7Var.s2;
                    if (m85Var != null) {
                        m85Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                pv7Var.a1();
                return;
            default:
                pv7Var.dismiss();
                return;
        }
    }
}
