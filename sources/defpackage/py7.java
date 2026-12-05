package defpackage;
public final class py7 implements Runnable {
    public final byte a;
    public final ty7 b;

    public py7(ty7 ty7Var, byte b) {
        this.a = b;
        this.b = ty7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty7 ty7Var = this.b;
        switch (b) {
            case 0:
                if (ty7Var.g2) {
                    ty7Var.g2 = false;
                    ty7Var.Y1.setLoading(false);
                    ty7Var.V0();
                    return;
                }
                return;
            case 1:
                if (!ty7Var.e2) {
                    ty7Var.e2 = true;
                    ty7Var.d2 = false;
                    ty7Var.c2 = false;
                    ty7Var.dismiss();
                    Runnable runnable = ty7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!ty7Var.f2) {
                    ty7Var.f2 = true;
                    na5 na5Var = ty7Var.o2;
                    if (na5Var != null) {
                        na5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ty7Var.U0();
                return;
            default:
                ty7Var.dismiss();
                return;
        }
    }
}
