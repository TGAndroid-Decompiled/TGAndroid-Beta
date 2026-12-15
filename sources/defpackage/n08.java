package defpackage;
public final class n08 implements Runnable {
    public final byte a;
    public final r08 b;

    public n08(r08 r08Var, byte b) {
        this.a = b;
        this.b = r08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                if (r08Var.g2) {
                    r08Var.g2 = false;
                    r08Var.Y1.setLoading(false);
                    r08Var.V0();
                    return;
                }
                return;
            case 1:
                if (!r08Var.e2) {
                    r08Var.e2 = true;
                    r08Var.d2 = false;
                    r08Var.c2 = false;
                    r08Var.dismiss();
                    Runnable runnable = r08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!r08Var.f2) {
                    r08Var.f2 = true;
                    tc5 tc5Var = r08Var.o2;
                    if (tc5Var != null) {
                        tc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                r08Var.U0();
                return;
            default:
                r08Var.dismiss();
                return;
        }
    }
}
