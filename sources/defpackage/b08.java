package defpackage;
public final class b08 implements Runnable {
    public final byte a;
    public final f08 b;

    public b08(f08 f08Var, byte b) {
        this.a = b;
        this.b = f08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f08 f08Var = this.b;
        switch (b) {
            case 0:
                if (f08Var.g2) {
                    f08Var.g2 = false;
                    f08Var.Y1.setLoading(false);
                    f08Var.V0();
                    return;
                }
                return;
            case 1:
                if (!f08Var.e2) {
                    f08Var.e2 = true;
                    f08Var.d2 = false;
                    f08Var.c2 = false;
                    f08Var.dismiss();
                    Runnable runnable = f08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!f08Var.f2) {
                    f08Var.f2 = true;
                    yb5 yb5Var = f08Var.o2;
                    if (yb5Var != null) {
                        yb5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                f08Var.U0();
                return;
            default:
                f08Var.dismiss();
                return;
        }
    }
}
