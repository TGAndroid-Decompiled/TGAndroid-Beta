package defpackage;
public final class as1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final yx1 c;
    public final boolean d;

    public as1(int i, yx1 yx1Var, boolean z) {
        this.b = i;
        this.c = yx1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        yx1 yx1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                yx1Var.ud(b2, z);
                return;
            default:
                if (b2 != 2) {
                    yx1Var.qa();
                    yx1Var.Pc();
                }
                zt2.f(d61.b0(yx1Var), b2, z);
                return;
        }
    }

    public as1(yx1 yx1Var, boolean z, int i) {
        this.c = yx1Var;
        this.d = z;
        this.b = i;
    }
}
