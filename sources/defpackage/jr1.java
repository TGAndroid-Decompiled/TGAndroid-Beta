package defpackage;
public final class jr1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final ne9 e;
    public final float f;
    public final float h;
    public final af9 n;
    public final dc7 r;
    public final yv1 s;

    public jr1(yv1 yv1Var, boolean z, boolean z2, int i, boolean z3, ne9 ne9Var, float f, float f2, af9 af9Var, dc7 dc7Var) {
        this.s = yv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = ne9Var;
        this.f = f;
        this.h = f2;
        this.n = af9Var;
        this.r = dc7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            yv1 yv1Var = this.s;
            if (yv1Var.sd != null) {
                yv1Var.sd = null;
                if (this.b) {
                    yv1Var.G6(new ir1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    yv1Var.G6(new oj1(this, this.r, (byte) 21));
                }
                yv1Var.T5(true);
            }
        }
    }
}
