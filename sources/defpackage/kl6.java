package defpackage;
public final class kl6 implements Runnable {
    public final byte a = 1;
    public final no6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public kl6(no6 no6Var, int i, boolean z, boolean z2) {
        this.b = no6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                no6Var.N1(z3, z2, z);
                return;
            default:
                boolean z4 = no6Var.K;
                no6Var.K = z3;
                no6Var.N1(z2, z, true);
                no6Var.K = z4;
                return;
        }
    }

    public kl6(no6 no6Var, boolean z, boolean z2, boolean z3) {
        this.b = no6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
