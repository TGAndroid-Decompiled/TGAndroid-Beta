package defpackage;
public final class pi6 implements Runnable {
    public final byte a = 1;
    public final sl6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public pi6(sl6 sl6Var, int i, boolean z, boolean z2) {
        this.b = sl6Var;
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
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                sl6Var.L1(z3, z2, z);
                return;
            default:
                boolean z4 = sl6Var.K;
                sl6Var.K = z3;
                sl6Var.L1(z2, z, true);
                sl6Var.K = z4;
                return;
        }
    }

    public pi6(sl6 sl6Var, boolean z, boolean z2, boolean z3) {
        this.b = sl6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
