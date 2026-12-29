package defpackage;
public final class f5b {
    public ck7 a;
    public ule b;
    public int c;
    public int d;
    public float e;

    public final void a(ck7 ck7Var) {
        int a;
        int i;
        this.a = ck7Var;
        if (ck7Var == null) {
            this.c = yle.u0(yle.u8, this.b);
            this.d = yle.u0(yle.m8, this.b);
            this.c = so2.f(this.e, this.c, 603979776);
            this.d = so2.f(this.e, this.d, -1);
            return;
        }
        int c = ck7Var.c(yle.I.o());
        int d = ck7Var.d(yle.I.o());
        ule uleVar = this.b;
        int f = so2.f(0.75f, d, c);
        if (nm.B(f) > 0.721f) {
            a = yle.u0(yle.p6, uleVar);
        } else {
            a = yle.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (nm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = so2.f(this.e, this.c, 603979776);
        this.d = so2.f(this.e, this.d, -1);
    }
}
