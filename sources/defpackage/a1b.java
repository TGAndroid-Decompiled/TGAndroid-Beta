package defpackage;
public final class a1b {
    public qg7 a;
    public stb b;
    public int c;
    public int d;
    public float e;

    public final void a(qg7 qg7Var) {
        int a;
        int i;
        this.a = qg7Var;
        if (qg7Var == null) {
            this.c = wtb.v0(wtb.A8, this.b);
            this.d = wtb.v0(wtb.s8, this.b);
            this.c = mo2.f(this.e, this.c, 603979776);
            this.d = mo2.f(this.e, this.d, -1);
            return;
        }
        int c = qg7Var.c(wtb.I.o());
        int d = qg7Var.d(wtb.I.o());
        stb stbVar = this.b;
        int f = mo2.f(0.75f, d, c);
        if (pl.B(f) > 0.721f) {
            a = wtb.v0(wtb.v6, stbVar);
        } else {
            a = wtb.a(0.08f, -0.08f, f);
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
