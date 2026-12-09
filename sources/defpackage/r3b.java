package defpackage;
public final class r3b {
    public ni7 a;
    public iwb b;
    public int c;
    public int d;
    public float e;

    public final void a(ni7 ni7Var) {
        int a;
        int i;
        this.a = ni7Var;
        if (ni7Var == null) {
            this.c = nwb.w0(nwb.A8, this.b);
            this.d = nwb.w0(nwb.s8, this.b);
            this.c = vo2.f(this.e, this.c, 603979776);
            this.d = vo2.f(this.e, this.d, -1);
            return;
        }
        int c = ni7Var.c(nwb.I.o());
        int d = ni7Var.d(nwb.I.o());
        iwb iwbVar = this.b;
        int f = vo2.f(0.75f, d, c);
        if (bm.B(f) > 0.721f) {
            a = nwb.w0(nwb.v6, iwbVar);
        } else {
            a = nwb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (bm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = vo2.f(this.e, this.c, 603979776);
        this.d = vo2.f(this.e, this.d, -1);
    }
}
