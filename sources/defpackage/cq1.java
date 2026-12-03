package defpackage;
public final class cq1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final cw1 c;
    public final boolean d;

    public cq1(int i, cw1 cw1Var, boolean z) {
        this.b = i;
        this.c = cw1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        cw1 cw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                cw1Var.gd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    cw1Var.ja();
                    cw1Var.Cc();
                }
                xq2.f(c41.b0(cw1Var), b2, z);
                return;
        }
    }

    public cq1(cw1 cw1Var, boolean z, int i) {
        this.c = cw1Var;
        this.d = z;
        this.b = i;
    }
}
