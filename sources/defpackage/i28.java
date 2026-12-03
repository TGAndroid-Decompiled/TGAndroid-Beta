package defpackage;
public final class i28 implements Runnable {
    public final byte a;
    public final l28 b;

    public i28(l28 l28Var, byte b) {
        this.a = b;
        this.b = l28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.c = null;
                xt8 xt8Var = l28Var.a;
                if (xt8Var != null) {
                    xt8Var.Z();
                    return;
                }
                return;
            default:
                l28Var.b();
                return;
        }
    }
}
