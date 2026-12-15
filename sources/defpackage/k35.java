package defpackage;
public final class k35 implements Runnable {
    public final byte a;
    public final m35 b;
    public final boolean c;

    public k35(m35 m35Var, boolean z, byte b) {
        this.a = b;
        this.b = m35Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        m35 m35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    m35Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    m35Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
