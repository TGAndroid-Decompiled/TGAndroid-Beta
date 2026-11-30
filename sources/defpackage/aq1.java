package defpackage;
public final class aq1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final w79 e;
    public final float f;
    public final float h;
    public final k89 n;
    public final a77 r;
    public final cv1 s;

    public aq1(cv1 cv1Var, boolean z, boolean z2, int i, boolean z3, w79 w79Var, float f, float f2, k89 k89Var, a77 a77Var) {
        this.s = cv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = w79Var;
        this.f = f;
        this.h = f2;
        this.n = k89Var;
        this.r = a77Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            cv1 cv1Var = this.s;
            if (cv1Var.bd != null) {
                cv1Var.bd = null;
                if (this.b) {
                    cv1Var.y6(new zp1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    cv1Var.y6(new lj1(this, this.r, (byte) 20));
                }
                cv1Var.L5(true);
            }
        }
    }
}
