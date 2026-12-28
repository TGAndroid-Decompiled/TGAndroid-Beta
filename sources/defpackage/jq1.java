package defpackage;
public final class jq1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final yv1 c;
    public final boolean d;

    public jq1(int i, yv1 yv1Var, boolean z) {
        this.b = i;
        this.c = yv1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        yv1 yv1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                yv1Var.zd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    yv1Var.ua();
                    yv1Var.Tc();
                }
                cr2.f(u41.b0(yv1Var), b2, z);
                return;
        }
    }

    public jq1(yv1 yv1Var, boolean z, int i) {
        this.c = yv1Var;
        this.d = z;
        this.b = i;
    }
}
