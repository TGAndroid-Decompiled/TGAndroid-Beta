package defpackage;
public final class fm6 implements Runnable {
    public final byte a = 1;
    public final kp6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public fm6(kp6 kp6Var, int i, boolean z, boolean z2) {
        this.b = kp6Var;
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
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                kp6Var.c2(z3, z2, z);
                return;
            default:
                boolean z4 = kp6Var.N;
                kp6Var.N = z3;
                kp6Var.c2(z2, z, true);
                kp6Var.N = z4;
                return;
        }
    }

    public fm6(kp6 kp6Var, boolean z, boolean z2, boolean z3) {
        this.b = kp6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
