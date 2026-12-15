package defpackage;
public final class t08 implements Runnable {
    public final byte a;
    public final x08 b;

    public t08(x08 x08Var, byte b) {
        this.a = b;
        this.b = x08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x08 x08Var = this.b;
        switch (b) {
            case 0:
                if (x08Var.g2) {
                    x08Var.g2 = false;
                    x08Var.Y1.setLoading(false);
                    x08Var.V0();
                    return;
                }
                return;
            case 1:
                if (!x08Var.e2) {
                    x08Var.e2 = true;
                    x08Var.d2 = false;
                    x08Var.c2 = false;
                    x08Var.dismiss();
                    Runnable runnable = x08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!x08Var.f2) {
                    x08Var.f2 = true;
                    yc5 yc5Var = x08Var.o2;
                    if (yc5Var != null) {
                        yc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                x08Var.U0();
                return;
            default:
                x08Var.dismiss();
                return;
        }
    }
}
