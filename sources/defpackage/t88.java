package defpackage;
public final class t88 implements Runnable {
    public final byte a;
    public final x88 b;

    public t88(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                if (x88Var.j2) {
                    x88Var.j2 = false;
                    x88Var.b2.setLoading(false);
                    x88Var.W0();
                    return;
                }
                return;
            case 1:
                if (!x88Var.h2) {
                    x88Var.h2 = true;
                    x88Var.g2 = false;
                    x88Var.f2 = false;
                    x88Var.dismiss();
                    Runnable runnable = x88Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!x88Var.i2) {
                    x88Var.i2 = true;
                    Runnable runnable2 = x88Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                x88Var.V0();
                return;
            default:
                x88Var.dismiss();
                return;
        }
    }
}
