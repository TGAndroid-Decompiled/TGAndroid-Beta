package defpackage;
public final class kq1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final kw1 c;
    public final boolean d;

    public kq1(int i, kw1 kw1Var, boolean z) {
        this.b = i;
        this.c = kw1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        kw1 kw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                kw1Var.id(b2, z);
                return;
            default:
                if (b2 != 2) {
                    kw1Var.ja();
                    kw1Var.Ec();
                }
                gr2.f(m41.b0(kw1Var), b2, z);
                return;
        }
    }

    public kq1(kw1 kw1Var, boolean z, int i) {
        this.c = kw1Var;
        this.d = z;
        this.b = i;
    }
}
