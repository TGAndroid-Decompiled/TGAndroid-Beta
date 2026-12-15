package defpackage;
public final class f5b {
    public dj7 a;
    public cyb b;
    public int c;
    public int d;
    public float e;

    public final void a(dj7 dj7Var) {
        int a;
        int i;
        this.a = dj7Var;
        if (dj7Var == null) {
            this.c = gyb.u0(gyb.u8, this.b);
            this.d = gyb.u0(gyb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = dj7Var.c(gyb.I.o());
        int d = dj7Var.d(gyb.I.o());
        cyb cybVar = this.b;
        int f = hp2.f(0.75f, d, c);
        if (bm.B(f) > 0.721f) {
            a = gyb.u0(gyb.p6, cybVar);
        } else {
            a = gyb.a(0.08f, -0.08f, f);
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
