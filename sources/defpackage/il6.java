package defpackage;
public final class il6 implements Runnable {
    public final byte a = 1;
    public final lo6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public il6(lo6 lo6Var, int i, boolean z, boolean z2) {
        this.b = lo6Var;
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
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                lo6Var.N1(z3, z2, z);
                return;
            default:
                boolean z4 = lo6Var.K;
                lo6Var.K = z3;
                lo6Var.N1(z2, z, true);
                lo6Var.K = z4;
                return;
        }
    }

    public il6(lo6 lo6Var, boolean z, boolean z2, boolean z3) {
        this.b = lo6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
