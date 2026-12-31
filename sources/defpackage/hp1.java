package defpackage;
public final class hp1 implements Runnable {
    public final byte a;
    public final l00 b;

    public hp1(l00 l00Var, byte b) {
        this.a = b;
        this.b = l00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l00 l00Var = this.b;
        switch (b) {
            case 0:
                pm.J3(l00Var);
                return;
            default:
                hm8 hm8Var = (hm8) l00Var.j2;
                hc2 hc2Var = hm8Var.n;
                if (hc2Var != null && hc2Var.getDelegate() != null) {
                    hm8Var.n.getDelegate().m1(hm8Var.n, false);
                    return;
                }
                return;
        }
    }
}
