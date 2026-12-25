package defpackage;
public final class m25 implements Runnable {
    public final byte a;
    public final n25 b;

    public m25(n25 n25Var, byte b) {
        this.a = b;
        this.b = n25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n25 n25Var = this.b;
        switch (b) {
            case 0:
                if (n25Var.d.N == n25Var) {
                    n25Var.d.d0 = false;
                    n25Var.d.e0 = null;
                    n25Var.d.h();
                    return;
                }
                return;
            default:
                if (n25Var.d.N == n25Var && !n25Var.b) {
                    n25Var.d.d0 = true;
                    Runnable runnable = n25Var.d.e0;
                    n25Var.d.e0 = null;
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
