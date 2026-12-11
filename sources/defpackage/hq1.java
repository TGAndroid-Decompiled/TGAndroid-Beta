package defpackage;
public final class hq1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final hw1 c;
    public final boolean d;

    public hq1(int i, hw1 hw1Var, boolean z) {
        this.b = i;
        this.c = hw1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        hw1 hw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                hw1Var.jd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    hw1Var.ka();
                    hw1Var.Fc();
                }
                fr2.f(m41.b0(hw1Var), b2, z);
                return;
        }
    }

    public hq1(hw1 hw1Var, boolean z, int i) {
        this.c = hw1Var;
        this.d = z;
        this.b = i;
    }
}
