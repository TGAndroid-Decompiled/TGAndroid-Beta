package defpackage;
public final class vh6 implements Runnable {
    public final byte a = 1;
    public final yk6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public vh6(yk6 yk6Var, int i, boolean z, boolean z2) {
        this.b = yk6Var;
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
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                yk6Var.K1(z3, z2, z);
                return;
            default:
                boolean z4 = yk6Var.K;
                yk6Var.K = z3;
                yk6Var.K1(z2, z, true);
                yk6Var.K = z4;
                return;
        }
    }

    public vh6(yk6 yk6Var, boolean z, boolean z2, boolean z3) {
        this.b = yk6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
