package defpackage;
public final class cza {
    public ue7 a;
    public trb b;
    public int c;
    public int d;
    public float e;

    public final void a(ue7 ue7Var) {
        int a;
        int i;
        this.a = ue7Var;
        if (ue7Var == null) {
            this.c = xrb.v0(xrb.A8, this.b);
            this.d = xrb.v0(xrb.s8, this.b);
            this.c = fn2.f(this.e, this.c, 603979776);
            this.d = fn2.f(this.e, this.d, -1);
            return;
        }
        int c = ue7Var.c(xrb.I.o());
        int d = ue7Var.d(xrb.I.o());
        trb trbVar = this.b;
        int f = fn2.f(0.75f, d, c);
        if (hl.B(f) > 0.721f) {
            a = xrb.v0(xrb.v6, trbVar);
        } else {
            a = xrb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (hl.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = fn2.f(this.e, this.c, 603979776);
        this.d = fn2.f(this.e, this.d, -1);
    }
}
