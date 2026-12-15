package defpackage;
public final class c5b {
    public aj7 a;
    public yxb b;
    public int c;
    public int d;
    public float e;

    public final void a(aj7 aj7Var) {
        int a;
        int i;
        this.a = aj7Var;
        if (aj7Var == null) {
            this.c = cyb.u0(cyb.u8, this.b);
            this.d = cyb.u0(cyb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = aj7Var.c(cyb.I.o());
        int d = aj7Var.d(cyb.I.o());
        yxb yxbVar = this.b;
        int f = hp2.f(0.75f, d, c);
        if (bm.B(f) > 0.721f) {
            a = cyb.u0(cyb.p6, yxbVar);
        } else {
            a = cyb.a(0.08f, -0.08f, f);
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
