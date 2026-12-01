package defpackage;
public final class fv4 implements Runnable {
    public final byte a;
    public final gv4 b;

    public fv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                if (gv4Var.d.K == gv4Var) {
                    gv4Var.d.a0 = false;
                    gv4Var.d.b0 = null;
                    gv4Var.d.h();
                    return;
                }
                return;
            default:
                if (gv4Var.d.K == gv4Var && !gv4Var.b) {
                    gv4Var.d.a0 = true;
                    Runnable runnable = gv4Var.d.b0;
                    gv4Var.d.b0 = null;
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
