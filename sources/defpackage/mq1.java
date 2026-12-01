package defpackage;
public final class mq1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final y89 e;
    public final float f;
    public final float h;
    public final m99 n;
    public final a87 r;
    public final ov1 s;

    public mq1(ov1 ov1Var, boolean z, boolean z2, int i, boolean z3, y89 y89Var, float f, float f2, m99 m99Var, a87 a87Var) {
        this.s = ov1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = y89Var;
        this.f = f;
        this.h = f2;
        this.n = m99Var;
        this.r = a87Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            ov1 ov1Var = this.s;
            if (ov1Var.bd != null) {
                ov1Var.bd = null;
                if (this.b) {
                    ov1Var.y6(new lq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    ov1Var.y6(new xj1(this, this.r, (byte) 20));
                }
                ov1Var.L5(true);
            }
        }
    }
}
