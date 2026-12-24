package defpackage;
public final class rp1 implements Runnable {
    public final byte a;
    public final b00 b;

    public rp1(b00 b00Var, byte b) {
        this.a = b;
        this.b = b00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b00 b00Var = this.b;
        switch (b) {
            case 0:
                bm.I3(b00Var);
                return;
            default:
                kr8 kr8Var = (kr8) b00Var.g2;
                yd2 yd2Var = kr8Var.n;
                if (yd2Var != null && yd2Var.getDelegate() != null) {
                    kr8Var.n.getDelegate().t1(kr8Var.n, false);
                    return;
                }
                return;
        }
    }
}
