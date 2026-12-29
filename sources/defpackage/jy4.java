package defpackage;
public final class jy4 implements Runnable {
    public final byte a;
    public final ky4 b;

    public jy4(ky4 ky4Var, byte b) {
        this.a = b;
        this.b = ky4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ky4 ky4Var = this.b;
        switch (b) {
            case 0:
                if (ky4Var.d.N == ky4Var) {
                    ky4Var.d.d0 = false;
                    ky4Var.d.e0 = null;
                    ky4Var.d.h();
                    return;
                }
                return;
            default:
                if (ky4Var.d.N == ky4Var && !ky4Var.b) {
                    ky4Var.d.d0 = true;
                    Runnable runnable = ky4Var.d.e0;
                    ky4Var.d.e0 = null;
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
