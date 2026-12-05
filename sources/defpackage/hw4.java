package defpackage;
public final class hw4 implements Runnable {
    public final byte a;
    public final iw4 b;

    public hw4(iw4 iw4Var, byte b) {
        this.a = b;
        this.b = iw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iw4 iw4Var = this.b;
        switch (b) {
            case 0:
                if (iw4Var.d.K == iw4Var) {
                    iw4Var.d.a0 = false;
                    iw4Var.d.b0 = null;
                    iw4Var.d.h();
                    return;
                }
                return;
            default:
                if (iw4Var.d.K == iw4Var && !iw4Var.b) {
                    iw4Var.d.a0 = true;
                    Runnable runnable = iw4Var.d.b0;
                    iw4Var.d.b0 = null;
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
