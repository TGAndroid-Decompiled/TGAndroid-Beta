package defpackage;
public final class gq1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final gw1 c;
    public final boolean d;

    public gq1(int i, gw1 gw1Var, boolean z) {
        this.b = i;
        this.c = gw1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        gw1 gw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                gw1Var.hd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    gw1Var.ga();
                    gw1Var.Cc();
                }
                rr2.f(m41.b0(gw1Var), b2, z);
                return;
        }
    }

    public gq1(gw1 gw1Var, boolean z, int i) {
        this.c = gw1Var;
        this.d = z;
        this.b = i;
    }
}
