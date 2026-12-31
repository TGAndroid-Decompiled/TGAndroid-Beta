package defpackage;
public final class qq1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final c99 e;
    public final float f;
    public final float h;
    public final p99 n;
    public final z77 r;
    public final wu1 s;

    public qq1(wu1 wu1Var, boolean z, boolean z2, int i, boolean z3, c99 c99Var, float f, float f2, p99 p99Var, z77 z77Var) {
        this.s = wu1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = c99Var;
        this.f = f;
        this.h = f2;
        this.n = p99Var;
        this.r = z77Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            wu1 wu1Var = this.s;
            if (wu1Var.sd != null) {
                wu1Var.sd = null;
                if (this.b) {
                    wu1Var.G6(new pq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    wu1Var.G6(new xi1(this, this.r, (byte) 21));
                }
                wu1Var.T5(true);
            }
        }
    }
}
