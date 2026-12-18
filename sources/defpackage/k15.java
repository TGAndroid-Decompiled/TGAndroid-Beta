package defpackage;
public final class k15 implements Runnable {
    public final byte a;
    public final l15 b;

    public k15(l15 l15Var, byte b) {
        this.a = b;
        this.b = l15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l15 l15Var = this.b;
        switch (b) {
            case 0:
                if (l15Var.d.N == l15Var) {
                    l15Var.d.d0 = false;
                    l15Var.d.e0 = null;
                    l15Var.d.h();
                    return;
                }
                return;
            default:
                if (l15Var.d.N == l15Var && !l15Var.b) {
                    l15Var.d.d0 = true;
                    Runnable runnable = l15Var.d.e0;
                    l15Var.d.e0 = null;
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
