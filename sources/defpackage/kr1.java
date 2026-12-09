package defpackage;
public final class kr1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final nc9 e;
    public final float f;
    public final float h;
    public final bd9 n;
    public final pa7 r;
    public final kw1 s;

    public kr1(kw1 kw1Var, boolean z, boolean z2, int i, boolean z3, nc9 nc9Var, float f, float f2, bd9 bd9Var, pa7 pa7Var) {
        this.s = kw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = nc9Var;
        this.f = f;
        this.h = f2;
        this.n = bd9Var;
        this.r = pa7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            kw1 kw1Var = this.s;
            if (kw1Var.gd != null) {
                kw1Var.gd = null;
                if (this.b) {
                    kw1Var.z6(new jr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    kw1Var.z6(new hk1(this, this.r, (byte) 21));
                }
                kw1Var.M5(true);
            }
        }
    }
}
