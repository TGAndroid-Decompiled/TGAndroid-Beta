package defpackage;
public final class ew2 implements Runnable {
    public final byte a;
    public final qw2 b;

    public ew2(qw2 qw2Var, byte b) {
        this.a = b;
        this.b = qw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qw2 qw2Var = this.b;
        switch (b) {
            case 0:
                qw2Var.e0();
                return;
            case 1:
                if (qw2Var.K) {
                    qw2Var.d.d.requestFocus();
                    bm.I3(qw2Var.d.d);
                    return;
                }
                return;
            default:
                qw2Var.presentFragment(zv1.fa(qw2Var.I), true);
                return;
        }
    }
}
