package defpackage;
public final class iw5 implements Runnable {
    public final byte a;
    public final lw5 b;

    public iw5(lw5 lw5Var, byte b) {
        this.a = b;
        this.b = lw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lw5 lw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = lw5Var.A;
                if (e21Var != null) {
                    lw5Var.a.g(e21Var);
                    lw5Var.A = null;
                    return;
                }
                return;
            default:
                lw5Var.a(null, true, null);
                return;
        }
    }
}
