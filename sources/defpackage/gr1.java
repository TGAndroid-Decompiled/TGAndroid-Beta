package defpackage;
public final class gr1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final jd9 e;
    public final float f;
    public final float h;
    public final xd9 n;
    public final ab7 r;
    public final gw1 s;

    public gr1(gw1 gw1Var, boolean z, boolean z2, int i, boolean z3, jd9 jd9Var, float f, float f2, xd9 xd9Var, ab7 ab7Var) {
        this.s = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = jd9Var;
        this.f = f;
        this.h = f2;
        this.n = xd9Var;
        this.r = ab7Var;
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
