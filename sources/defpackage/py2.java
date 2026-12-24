package defpackage;
public final class py2 implements Runnable {
    public final byte a;
    public final bz2 b;

    public py2(bz2 bz2Var, byte b) {
        this.a = b;
        this.b = bz2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bz2 bz2Var = this.b;
        switch (b) {
            case 0:
                bz2Var.l0();
                return;
            case 1:
                if (bz2Var.N) {
                    bz2Var.d.d.requestFocus();
                    cn.I3(bz2Var.d.d);
                    return;
                }
                return;
            default:
                bz2Var.presentFragment(yx1.na(bz2Var.L), true);
                return;
        }
    }
}
