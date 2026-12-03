package defpackage;
public final class fx7 implements Runnable {
    public final byte a;
    public final jx7 b;

    public fx7(jx7 jx7Var, byte b) {
        this.a = b;
        this.b = jx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jx7 jx7Var = this.b;
        switch (b) {
            case 0:
                if (jx7Var.g2) {
                    jx7Var.g2 = false;
                    jx7Var.Y1.setLoading(false);
                    jx7Var.V0();
                    return;
                }
                return;
            case 1:
                if (!jx7Var.e2) {
                    jx7Var.e2 = true;
                    jx7Var.d2 = false;
                    jx7Var.c2 = false;
                    jx7Var.dismiss();
                    Runnable runnable = jx7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!jx7Var.f2) {
                    jx7Var.f2 = true;
                    da5 da5Var = jx7Var.o2;
                    if (da5Var != null) {
                        da5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                jx7Var.U0();
                return;
            default:
                jx7Var.dismiss();
                return;
        }
    }
}
