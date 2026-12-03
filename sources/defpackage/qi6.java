package defpackage;
public final class qi6 implements Runnable {
    public final byte a = 1;
    public final tl6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public qi6(tl6 tl6Var, int i, boolean z, boolean z2) {
        this.b = tl6Var;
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
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.L1(z3, z2, z);
                return;
            default:
                boolean z4 = tl6Var.K;
                tl6Var.K = z3;
                tl6Var.L1(z2, z, true);
                tl6Var.K = z4;
                return;
        }
    }

    public qi6(tl6 tl6Var, boolean z, boolean z2, boolean z3) {
        this.b = tl6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
