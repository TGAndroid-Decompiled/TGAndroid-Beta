package defpackage;
public final class ng6 implements Runnable {
    public final byte a = 1;
    public final rj6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public ng6(rj6 rj6Var, int i, boolean z, boolean z2) {
        this.b = rj6Var;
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
        rj6 rj6Var = this.b;
        switch (b) {
            case 0:
                rj6Var.L1(z3, z2, z);
                return;
            default:
                boolean z4 = rj6Var.K;
                rj6Var.K = z3;
                rj6Var.L1(z2, z, true);
                rj6Var.K = z4;
                return;
        }
    }

    public ng6(rj6 rj6Var, boolean z, boolean z2, boolean z3) {
        this.b = rj6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
