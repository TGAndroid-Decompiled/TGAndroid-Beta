package defpackage;
public final class rr6 implements Runnable {
    public final byte a = 1;
    public final xu6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public rr6(xu6 xu6Var, int i, boolean z, boolean z2) {
        this.b = xu6Var;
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
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                xu6Var.c2(z3, z2, z);
                return;
            default:
                boolean z4 = xu6Var.N;
                xu6Var.N = z3;
                xu6Var.c2(z2, z, true);
                xu6Var.N = z4;
                return;
        }
    }

    public rr6(xu6 xu6Var, boolean z, boolean z2, boolean z3) {
        this.b = xu6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
