package defpackage;
public final class mw4 implements Runnable {
    public final byte a;
    public final nw4 b;

    public mw4(nw4 nw4Var, byte b) {
        this.a = b;
        this.b = nw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nw4 nw4Var = this.b;
        switch (b) {
            case 0:
                if (nw4Var.d.K == nw4Var) {
                    nw4Var.d.a0 = false;
                    nw4Var.d.b0 = null;
                    nw4Var.d.h();
                    return;
                }
                return;
            default:
                if (nw4Var.d.K == nw4Var && !nw4Var.b) {
                    nw4Var.d.a0 = true;
                    Runnable runnable = nw4Var.d.b0;
                    nw4Var.d.b0 = null;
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
