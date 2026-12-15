package defpackage;
public final class fx4 implements Runnable {
    public final byte a;
    public final gx4 b;

    public fx4(gx4 gx4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                if (gx4Var.d.K == gx4Var) {
                    gx4Var.d.a0 = false;
                    gx4Var.d.b0 = null;
                    gx4Var.d.h();
                    return;
                }
                return;
            default:
                if (gx4Var.d.K == gx4Var && !gx4Var.b) {
                    gx4Var.d.a0 = true;
                    Runnable runnable = gx4Var.d.b0;
                    gx4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
