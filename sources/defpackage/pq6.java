package defpackage;
public final class pq6 implements Runnable {
    public final byte a = 1;
    public final ut6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public pq6(ut6 ut6Var, int i, boolean z, boolean z2) {
        this.b = ut6Var;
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
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.U1(z3, z2, z);
                return;
            default:
                boolean z4 = ut6Var.N;
                ut6Var.N = z3;
                ut6Var.U1(z2, z, true);
                ut6Var.N = z4;
                return;
        }
    }

    public pq6(ut6 ut6Var, boolean z, boolean z2, boolean z3) {
        this.b = ut6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
