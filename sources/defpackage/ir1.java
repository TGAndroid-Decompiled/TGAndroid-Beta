package defpackage;
public final class ir1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final ec9 e;
    public final float f;
    public final float h;
    public final sc9 n;
    public final ca7 r;
    public final hw1 s;

    public ir1(hw1 hw1Var, boolean z, boolean z2, int i, boolean z3, ec9 ec9Var, float f, float f2, sc9 sc9Var, ca7 ca7Var) {
        this.s = hw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = ec9Var;
        this.f = f;
        this.h = f2;
        this.n = sc9Var;
        this.r = ca7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            hw1 hw1Var = this.s;
            if (hw1Var.kd != null) {
                hw1Var.kd = null;
                if (this.b) {
                    hw1Var.A6(new hr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    hw1Var.A6(new ek1(this, this.r, (byte) 21));
                }
                hw1Var.N5(true);
            }
        }
    }
}
