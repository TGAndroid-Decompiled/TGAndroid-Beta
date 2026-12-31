package defpackage;
public final class gj8 implements Runnable {
    public final byte a;
    public final ij8 b;

    public gj8(ij8 ij8Var, byte b) {
        this.a = b;
        this.b = ij8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ij8 ij8Var = this.b;
        switch (b) {
            case 0:
                ij8Var.d.a(false);
                return;
            default:
                Runnable runnable = ij8Var.L;
                ij8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ij8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
