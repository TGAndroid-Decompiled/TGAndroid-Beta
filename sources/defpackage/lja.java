package defpackage;
public final class lja implements Runnable {
    public final byte a;
    public final g10 b;

    public lja(g10 g10Var, byte b) {
        this.a = b;
        this.b = g10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g10 g10Var = this.b;
        switch (b) {
            case 0:
                cn.I3(((pia) g10Var.j2).h);
                return;
            default:
                g10Var.requestFocus();
                return;
        }
    }
}
