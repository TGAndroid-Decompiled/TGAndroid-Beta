package defpackage;
public final class ny2 implements Runnable {
    public final byte a;
    public final zy2 b;

    public ny2(zy2 zy2Var, byte b) {
        this.a = b;
        this.b = zy2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zy2 zy2Var = this.b;
        switch (b) {
            case 0:
                zy2Var.l0();
                return;
            case 1:
                if (zy2Var.N) {
                    zy2Var.d.d.requestFocus();
                    cn.I3(zy2Var.d.d);
                    return;
                }
                return;
            default:
                zy2Var.presentFragment(wx1.oa(zy2Var.L), true);
                return;
        }
    }
}
