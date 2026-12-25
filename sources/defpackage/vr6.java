package defpackage;
public final class vr6 implements Runnable {
    public final byte a = 1;
    public final bv6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public vr6(bv6 bv6Var, int i, boolean z, boolean z2) {
        this.b = bv6Var;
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
        bv6 bv6Var = this.b;
        switch (b) {
            case 0:
                bv6Var.c2(z3, z2, z);
                return;
            default:
                boolean z4 = bv6Var.N;
                bv6Var.N = z3;
                bv6Var.c2(z2, z, true);
                bv6Var.N = z4;
                return;
        }
    }

    public vr6(bv6 bv6Var, boolean z, boolean z2, boolean z3) {
        this.b = bv6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
