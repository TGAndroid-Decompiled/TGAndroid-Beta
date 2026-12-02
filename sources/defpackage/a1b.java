package defpackage;
public final class a1b {
    public pg7 a;
    public stb b;
    public int c;
    public int d;
    public float e;

    public final void a(pg7 pg7Var) {
        int a;
        int i;
        this.a = pg7Var;
        if (pg7Var == null) {
            this.c = xtb.v0(xtb.A8, this.b);
            this.d = xtb.v0(xtb.s8, this.b);
            this.c = lo2.f(this.e, this.c, 603979776);
            this.d = lo2.f(this.e, this.d, -1);
            return;
        }
        int c = pg7Var.c(xtb.I.o());
        int d = pg7Var.d(xtb.I.o());
        stb stbVar = this.b;
        int f = lo2.f(0.75f, d, c);
        if (ol.B(f) > 0.721f) {
            a = xtb.v0(xtb.v6, stbVar);
        } else {
            a = xtb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (ol.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = lo2.f(this.e, this.c, 603979776);
        this.d = lo2.f(this.e, this.d, -1);
    }
}
