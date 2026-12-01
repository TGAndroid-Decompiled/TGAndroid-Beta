package defpackage;
public final class uh6 implements Runnable {
    public final byte a = 1;
    public final xk6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public uh6(xk6 xk6Var, int i, boolean z, boolean z2) {
        this.b = xk6Var;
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
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                xk6Var.K1(z3, z2, z);
                return;
            default:
                boolean z4 = xk6Var.K;
                xk6Var.K = z3;
                xk6Var.K1(z2, z, true);
                xk6Var.K = z4;
                return;
        }
    }

    public uh6(xk6 xk6Var, boolean z, boolean z2, boolean z3) {
        this.b = xk6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
