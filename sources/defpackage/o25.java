package defpackage;
public final class o25 implements Runnable {
    public final byte a;
    public final p25 b;

    public o25(p25 p25Var, byte b) {
        this.a = b;
        this.b = p25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p25 p25Var = this.b;
        switch (b) {
            case 0:
                if (p25Var.d.N == p25Var) {
                    p25Var.d.d0 = false;
                    p25Var.d.e0 = null;
                    p25Var.d.h();
                    return;
                }
                return;
            default:
                if (p25Var.d.N == p25Var && !p25Var.b) {
                    p25Var.d.d0 = true;
                    Runnable runnable = p25Var.d.e0;
                    p25Var.d.e0 = null;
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
