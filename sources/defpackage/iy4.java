package defpackage;
public final class iy4 implements Runnable {
    public final byte a;
    public final jy4 b;

    public iy4(jy4 jy4Var, byte b) {
        this.a = b;
        this.b = jy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy4 jy4Var = this.b;
        switch (b) {
            case 0:
                if (jy4Var.d.N == jy4Var) {
                    jy4Var.d.d0 = false;
                    jy4Var.d.e0 = null;
                    jy4Var.d.h();
                    return;
                }
                return;
            default:
                if (jy4Var.d.N == jy4Var && !jy4Var.b) {
                    jy4Var.d.d0 = true;
                    Runnable runnable = jy4Var.d.e0;
                    jy4Var.d.e0 = null;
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
