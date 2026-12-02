package defpackage;
public final class g19 implements Runnable {
    public final byte a;
    public final m19 b;

    public g19(m19 m19Var, byte b) {
        this.a = b;
        this.b = m19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m19 m19Var = this.b;
        switch (b) {
            case 0:
                m19Var.e0 = true;
                return;
            case 1:
                m19Var.t();
                return;
            default:
                if (!m19Var.k0) {
                    tx6 tx6Var = m19Var.J;
                    tx6Var.getClass();
                    tx6Var.t(m19Var);
                    return;
                }
                return;
        }
    }
}
