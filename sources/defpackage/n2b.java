package defpackage;
public final class n2b {
    public ah7 a;
    public hvb b;
    public int c;
    public int d;
    public float e;

    public final void a(ah7 ah7Var) {
        int a;
        int i;
        this.a = ah7Var;
        if (ah7Var == null) {
            this.c = lvb.v0(lvb.A8, this.b);
            this.d = lvb.v0(lvb.s8, this.b);
            this.c = mo2.f(this.e, this.c, 603979776);
            this.d = mo2.f(this.e, this.d, -1);
            return;
        }
        int c = ah7Var.c(lvb.I.o());
        int d = ah7Var.d(lvb.I.o());
        hvb hvbVar = this.b;
        int f = mo2.f(0.75f, d, c);
        if (pl.B(f) > 0.721f) {
            a = lvb.v0(lvb.v6, hvbVar);
        } else {
            a = lvb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (pl.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = mo2.f(this.e, this.c, 603979776);
        this.d = mo2.f(this.e, this.d, -1);
    }
}
