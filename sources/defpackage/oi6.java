package defpackage;
public final class oi6 implements Runnable {
    public final byte a = 1;
    public final rl6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public oi6(rl6 rl6Var, int i, boolean z, boolean z2) {
        this.b = rl6Var;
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
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                rl6Var.L1(z3, z2, z);
                return;
            default:
                boolean z4 = rl6Var.K;
                rl6Var.K = z3;
                rl6Var.L1(z2, z, true);
                rl6Var.K = z4;
                return;
        }
    }

    public oi6(rl6 rl6Var, boolean z, boolean z2, boolean z3) {
        this.b = rl6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
