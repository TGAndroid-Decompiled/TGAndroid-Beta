package defpackage;
public final class m3b {
    public xi7 a;
    public wie b;
    public int c;
    public int d;
    public float e;

    public final void a(xi7 xi7Var) {
        int a;
        int i;
        this.a = xi7Var;
        if (xi7Var == null) {
            this.c = aje.u0(aje.u8, this.b);
            this.d = aje.u0(aje.m8, this.b);
            this.c = ro2.f(this.e, this.c, 603979776);
            this.d = ro2.f(this.e, this.d, -1);
            return;
        }
        int c = xi7Var.c(aje.I.o());
        int d = xi7Var.d(aje.I.o());
        wie wieVar = this.b;
        int f = ro2.f(0.75f, d, c);
        if (nm.B(f) > 0.721f) {
            a = aje.u0(aje.p6, wieVar);
        } else {
            a = aje.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (nm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = ro2.f(this.e, this.c, 603979776);
        this.d = ro2.f(this.e, this.d, -1);
    }
}
