package defpackage;
public final class gr1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final gd9 e;
    public final float f;
    public final float h;
    public final ud9 n;
    public final xa7 r;
    public final gw1 s;

    public gr1(gw1 gw1Var, boolean z, boolean z2, int i, boolean z3, gd9 gd9Var, float f, float f2, ud9 ud9Var, xa7 xa7Var) {
        this.s = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = gd9Var;
        this.f = f;
        this.h = f2;
        this.n = ud9Var;
        this.r = xa7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            gw1 gw1Var = this.s;
            if (gw1Var.jd != null) {
                gw1Var.jd = null;
                if (this.b) {
                    gw1Var.y6(new fr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    gw1Var.y6(new hk1(this, this.r, (byte) 19));
                }
                gw1Var.L5(true);
            }
        }
    }
}
