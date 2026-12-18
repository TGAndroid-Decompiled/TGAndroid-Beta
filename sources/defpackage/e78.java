package defpackage;
public final class e78 implements Runnable {
    public final byte a;
    public final i78 b;

    public e78(i78 i78Var, byte b) {
        this.a = b;
        this.b = i78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i78 i78Var = this.b;
        switch (b) {
            case 0:
                if (i78Var.j2) {
                    i78Var.j2 = false;
                    i78Var.b2.setLoading(false);
                    i78Var.V0();
                    return;
                }
                return;
            case 1:
                if (!i78Var.h2) {
                    i78Var.h2 = true;
                    i78Var.g2 = false;
                    i78Var.f2 = false;
                    i78Var.dismiss();
                    Runnable runnable = i78Var.p2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!i78Var.i2) {
                    i78Var.i2 = true;
                    rh5 rh5Var = i78Var.r2;
                    if (rh5Var != null) {
                        rh5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                i78Var.U0();
                return;
            default:
                i78Var.dismiss();
                return;
        }
    }
}
