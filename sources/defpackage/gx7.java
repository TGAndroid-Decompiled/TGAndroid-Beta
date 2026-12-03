package defpackage;
public final class gx7 implements Runnable {
    public final byte a;
    public final kx7 b;

    public gx7(kx7 kx7Var, byte b) {
        this.a = b;
        this.b = kx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kx7 kx7Var = this.b;
        switch (b) {
            case 0:
                if (kx7Var.g2) {
                    kx7Var.g2 = false;
                    kx7Var.Y1.setLoading(false);
                    kx7Var.V0();
                    return;
                }
                return;
            case 1:
                if (!kx7Var.e2) {
                    kx7Var.e2 = true;
                    kx7Var.d2 = false;
                    kx7Var.c2 = false;
                    kx7Var.dismiss();
                    Runnable runnable = kx7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!kx7Var.f2) {
                    kx7Var.f2 = true;
                    fa5 fa5Var = kx7Var.o2;
                    if (fa5Var != null) {
                        fa5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                kx7Var.U0();
                return;
            default:
                kx7Var.dismiss();
                return;
        }
    }
}
