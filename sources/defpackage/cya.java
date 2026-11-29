package defpackage;
public final class cya {
    public oe7 a;
    public wqb b;
    public int c;
    public int d;
    public float e;

    public final void a(oe7 oe7Var) {
        int a;
        int i;
        this.a = oe7Var;
        if (oe7Var == null) {
            this.c = brb.v0(brb.A8, this.b);
            this.d = brb.v0(brb.s8, this.b);
            this.c = co2.f(this.e, this.c, 603979776);
            this.d = co2.f(this.e, this.d, -1);
            return;
        }
        int c = oe7Var.c(brb.I.o());
        int d = oe7Var.d(brb.I.o());
        wqb wqbVar = this.b;
        int f = co2.f(0.75f, d, c);
        if (hm.B(f) > 0.721f) {
            a = brb.v0(brb.v6, wqbVar);
        } else {
            a = brb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (hm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = co2.f(this.e, this.c, 603979776);
        this.d = co2.f(this.e, this.d, -1);
    }
}
