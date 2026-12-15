package defpackage;
public final class r08 implements Runnable {
    public final byte a;
    public final v08 b;

    public r08(v08 v08Var, byte b) {
        this.a = b;
        this.b = v08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v08 v08Var = this.b;
        switch (b) {
            case 0:
                if (v08Var.g2) {
                    v08Var.g2 = false;
                    v08Var.Y1.setLoading(false);
                    v08Var.V0();
                    return;
                }
                return;
            case 1:
                if (!v08Var.e2) {
                    v08Var.e2 = true;
                    v08Var.d2 = false;
                    v08Var.c2 = false;
                    v08Var.dismiss();
                    Runnable runnable = v08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!v08Var.f2) {
                    v08Var.f2 = true;
                    wc5 wc5Var = v08Var.o2;
                    if (wc5Var != null) {
                        wc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                v08Var.U0();
                return;
            default:
                v08Var.dismiss();
                return;
        }
    }
}
