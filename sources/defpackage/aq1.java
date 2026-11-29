package defpackage;
public final class aq1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final zv1 c;
    public final boolean d;

    public aq1(int i, zv1 zv1Var, boolean z) {
        this.b = i;
        this.c = zv1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        zv1 zv1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                zv1Var.hd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    zv1Var.ka();
                    zv1Var.Ec();
                }
                mq2.f(d41.b0(zv1Var), b2, z);
                return;
        }
    }

    public aq1(zv1 zv1Var, boolean z, int i) {
        this.c = zv1Var;
        this.d = z;
        this.b = i;
    }
}
