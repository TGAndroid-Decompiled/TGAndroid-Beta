package defpackage;
public final class ar1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final s99 e;
    public final float f;
    public final float h;
    public final ga9 n;
    public final u87 r;
    public final cw1 s;

    public ar1(cw1 cw1Var, boolean z, boolean z2, int i, boolean z3, s99 s99Var, float f, float f2, ga9 ga9Var, u87 u87Var) {
        this.s = cw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = s99Var;
        this.f = f;
        this.h = f2;
        this.n = ga9Var;
        this.r = u87Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            cw1 cw1Var = this.s;
            if (cw1Var.bd != null) {
                cw1Var.bd = null;
                if (this.b) {
                    cw1Var.z6(new zq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    cw1Var.z6(new lk1(this, this.r, (byte) 20));
                }
                cw1Var.M5(true);
            }
        }
    }
}
