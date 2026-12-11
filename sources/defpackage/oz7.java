package defpackage;
public final class oz7 implements Runnable {
    public final byte a;
    public final sz7 b;

    public oz7(sz7 sz7Var, byte b) {
        this.a = b;
        this.b = sz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sz7 sz7Var = this.b;
        switch (b) {
            case 0:
                if (sz7Var.g2) {
                    sz7Var.g2 = false;
                    sz7Var.Y1.setLoading(false);
                    sz7Var.V0();
                    return;
                }
                return;
            case 1:
                if (!sz7Var.e2) {
                    sz7Var.e2 = true;
                    sz7Var.d2 = false;
                    sz7Var.c2 = false;
                    sz7Var.dismiss();
                    Runnable runnable = sz7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!sz7Var.f2) {
                    sz7Var.f2 = true;
                    yb5 yb5Var = sz7Var.o2;
                    if (yb5Var != null) {
                        yb5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                sz7Var.U0();
                return;
            default:
                sz7Var.dismiss();
                return;
        }
    }
}
