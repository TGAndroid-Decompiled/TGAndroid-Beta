package defpackage;
public final class fw5 implements Runnable {
    public final byte a;
    public final iw5 b;

    public fw5(iw5 iw5Var, byte b) {
        this.a = b;
        this.b = iw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iw5 iw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = iw5Var.A;
                if (e21Var != null) {
                    iw5Var.a.g(e21Var);
                    iw5Var.A = null;
                    return;
                }
                return;
            default:
                iw5Var.a(null, true, null);
                return;
        }
    }
}
