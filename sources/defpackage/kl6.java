package defpackage;
public final class kl6 implements Runnable {
    public final byte a = 1;
    public final po6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public kl6(po6 po6Var, int i, boolean z, boolean z2) {
        this.b = po6Var;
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
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                po6Var.c2(z3, z2, z);
                return;
            default:
                boolean z4 = po6Var.N;
                po6Var.N = z3;
                po6Var.c2(z2, z, true);
                po6Var.N = z4;
                return;
        }
    }

    public kl6(po6 po6Var, boolean z, boolean z2, boolean z3) {
        this.b = po6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
