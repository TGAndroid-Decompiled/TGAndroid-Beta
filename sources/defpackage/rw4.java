package defpackage;
public final class rw4 implements Runnable {
    public final byte a;
    public final sw4 b;

    public rw4(sw4 sw4Var, byte b) {
        this.a = b;
        this.b = sw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sw4 sw4Var = this.b;
        switch (b) {
            case 0:
                if (sw4Var.d.K == sw4Var) {
                    sw4Var.d.a0 = false;
                    sw4Var.d.b0 = null;
                    sw4Var.d.h();
                    return;
                }
                return;
            default:
                if (sw4Var.d.K == sw4Var && !sw4Var.b) {
                    sw4Var.d.a0 = true;
                    Runnable runnable = sw4Var.d.b0;
                    sw4Var.d.b0 = null;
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
