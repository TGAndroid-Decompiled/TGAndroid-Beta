package defpackage;
public final class qeb {
    public aq7 a;
    public krd b;
    public int c;
    public int d;
    public float e;

    public final void a(aq7 aq7Var) {
        int a;
        int i;
        this.a = aq7Var;
        if (aq7Var == null) {
            this.c = ord.u0(ord.u8, this.b);
            this.d = ord.u0(ord.m8, this.b);
            this.c = gr2.f(this.e, this.c, 603979776);
            this.d = gr2.f(this.e, this.d, -1);
            return;
        }
        int c = aq7Var.c(ord.I.o());
        int d = aq7Var.d(ord.I.o());
        krd krdVar = this.b;
        int f = gr2.f(0.75f, d, c);
        if (an.B(f) > 0.721f) {
            a = ord.u0(ord.p6, krdVar);
        } else {
            a = ord.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (an.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = gr2.f(this.e, this.c, 603979776);
        this.d = gr2.f(this.e, this.d, -1);
    }
}
