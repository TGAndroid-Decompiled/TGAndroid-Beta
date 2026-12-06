package defpackage;
public final class fr1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final ib9 e;
    public final float f;
    public final float h;
    public final wb9 n;
    public final k97 r;
    public final gw1 s;

    public fr1(gw1 gw1Var, boolean z, boolean z2, int i, boolean z3, ib9 ib9Var, float f, float f2, wb9 wb9Var, k97 k97Var) {
        this.s = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = ib9Var;
        this.f = f;
        this.h = f2;
        this.n = wb9Var;
        this.r = k97Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            gw1 gw1Var = this.s;
            if (gw1Var.gd != null) {
                gw1Var.gd = null;
                if (this.b) {
                    gw1Var.z6(new er1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    gw1Var.z6(new qk1(this, this.r, (byte) 20));
                }
                gw1Var.M5(true);
            }
        }
    }
}
