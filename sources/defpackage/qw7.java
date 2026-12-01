package defpackage;
public final class qw7 implements Runnable {
    public final byte a;
    public final uw7 b;

    public qw7(uw7 uw7Var, byte b) {
        this.a = b;
        this.b = uw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uw7 uw7Var = this.b;
        switch (b) {
            case 0:
                if (uw7Var.g2) {
                    uw7Var.g2 = false;
                    uw7Var.Y1.setLoading(false);
                    uw7Var.V0();
                    return;
                }
                return;
            case 1:
                if (!uw7Var.e2) {
                    uw7Var.e2 = true;
                    uw7Var.d2 = false;
                    uw7Var.c2 = false;
                    uw7Var.dismiss();
                    Runnable runnable = uw7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!uw7Var.f2) {
                    uw7Var.f2 = true;
                    j95 j95Var = uw7Var.o2;
                    if (j95Var != null) {
                        j95Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                uw7Var.U0();
                return;
            default:
                uw7Var.dismiss();
                return;
        }
    }
}
