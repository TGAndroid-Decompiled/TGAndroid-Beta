package defpackage;
public final class cr1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final zw1 c;
    public final boolean d;

    public cr1(int i, zw1 zw1Var, boolean z) {
        this.b = i;
        this.c = zw1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        zw1 zw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                zw1Var.od(b2, z);
                return;
            default:
                if (b2 != 2) {
                    zw1Var.na();
                    zw1Var.Jc();
                }
                ws2.f(d51.b0(zw1Var), b2, z);
                return;
        }
    }

    public cr1(zw1 zw1Var, boolean z, int i) {
        this.c = zw1Var;
        this.d = z;
        this.b = i;
    }
}
