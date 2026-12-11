package defpackage;
public final class jk6 implements Runnable {
    public final byte a = 1;
    public final nn6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public jk6(nn6 nn6Var, int i, boolean z, boolean z2) {
        this.b = nn6Var;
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
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.N1(z3, z2, z);
                return;
            default:
                boolean z4 = nn6Var.K;
                nn6Var.K = z3;
                nn6Var.N1(z2, z, true);
                nn6Var.K = z4;
                return;
        }
    }

    public jk6(nn6 nn6Var, boolean z, boolean z2, boolean z3) {
        this.b = nn6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
