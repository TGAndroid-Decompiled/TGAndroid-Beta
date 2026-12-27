package defpackage;
public final class i25 implements Runnable {
    public final byte a;
    public final j25 b;

    public i25(j25 j25Var, byte b) {
        this.a = b;
        this.b = j25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j25 j25Var = this.b;
        switch (b) {
            case 0:
                if (j25Var.d.N == j25Var) {
                    j25Var.d.d0 = false;
                    j25Var.d.e0 = null;
                    j25Var.d.h();
                    return;
                }
                return;
            default:
                if (j25Var.d.N == j25Var && !j25Var.b) {
                    j25Var.d.d0 = true;
                    Runnable runnable = j25Var.d.e0;
                    j25Var.d.e0 = null;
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
