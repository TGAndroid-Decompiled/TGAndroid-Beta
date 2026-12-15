package defpackage;
public final class d77 implements Runnable {
    public final byte a;
    public final m77 b;

    public d77(m77 m77Var, byte b) {
        this.a = b;
        this.b = m77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m77 m77Var = this.b;
        switch (b) {
            case 0:
                m77Var.e();
                return;
            case 1:
                m77.k(m77Var.q, true, true);
                return;
            default:
                m77Var.e();
                return;
        }
    }
}
