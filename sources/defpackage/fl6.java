package defpackage;
public final class fl6 implements Runnable {
    public final byte a = 1;
    public final io6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public fl6(io6 io6Var, int i, boolean z, boolean z2) {
        this.b = io6Var;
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
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                io6Var.N1(z3, z2, z);
                return;
            default:
                boolean z4 = io6Var.K;
                io6Var.K = z3;
                io6Var.N1(z2, z, true);
                io6Var.K = z4;
                return;
        }
    }

    public fl6(io6 io6Var, boolean z, boolean z2, boolean z3) {
        this.b = io6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
