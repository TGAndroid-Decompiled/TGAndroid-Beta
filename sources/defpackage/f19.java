package defpackage;
public final class f19 implements Runnable {
    public final byte a;
    public final l19 b;

    public f19(l19 l19Var, byte b) {
        this.a = b;
        this.b = l19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l19 l19Var = this.b;
        switch (b) {
            case 0:
                l19Var.e0 = true;
                return;
            case 1:
                l19Var.t();
                return;
            default:
                if (!l19Var.k0) {
                    sx6 sx6Var = l19Var.J;
                    sx6Var.getClass();
                    sx6Var.t(l19Var);
                    return;
                }
                return;
        }
    }
}
