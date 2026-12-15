package defpackage;
public final class d5b {
    public bj7 a;
    public ayb b;
    public int c;
    public int d;
    public float e;

    public final void a(bj7 bj7Var) {
        int a;
        int i;
        this.a = bj7Var;
        if (bj7Var == null) {
            this.c = eyb.u0(eyb.u8, this.b);
            this.d = eyb.u0(eyb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = bj7Var.c(eyb.I.o());
        int d = bj7Var.d(eyb.I.o());
        ayb aybVar = this.b;
        int f = hp2.f(0.75f, d, c);
        if (bm.B(f) > 0.721f) {
            a = eyb.u0(eyb.p6, aybVar);
        } else {
            a = eyb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (bm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = hp2.f(this.e, this.c, 603979776);
        this.d = hp2.f(this.e, this.d, -1);
    }
}
