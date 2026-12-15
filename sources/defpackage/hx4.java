package defpackage;
public final class hx4 implements Runnable {
    public final byte a;
    public final ix4 b;

    public hx4(ix4 ix4Var, byte b) {
        this.a = b;
        this.b = ix4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix4 ix4Var = this.b;
        switch (b) {
            case 0:
                if (ix4Var.d.K == ix4Var) {
                    ix4Var.d.a0 = false;
                    ix4Var.d.b0 = null;
                    ix4Var.d.h();
                    return;
                }
                return;
            default:
                if (ix4Var.d.K == ix4Var && !ix4Var.b) {
                    ix4Var.d.a0 = true;
                    Runnable runnable = ix4Var.d.b0;
                    ix4Var.d.b0 = null;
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
