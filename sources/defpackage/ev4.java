package defpackage;
public final class ev4 implements Runnable {
    public final byte a;
    public final fv4 b;

    public ev4(fv4 fv4Var, byte b) {
        this.a = b;
        this.b = fv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fv4 fv4Var = this.b;
        switch (b) {
            case 0:
                if (fv4Var.d.K == fv4Var) {
                    fv4Var.d.a0 = false;
                    fv4Var.d.b0 = null;
                    fv4Var.d.h();
                    return;
                }
                return;
            default:
                if (fv4Var.d.K == fv4Var && !fv4Var.b) {
                    fv4Var.d.a0 = true;
                    Runnable runnable = fv4Var.d.b0;
                    fv4Var.d.b0 = null;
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
