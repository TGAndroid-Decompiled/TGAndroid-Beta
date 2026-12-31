package defpackage;
public final class jya {
    public wf7 a;
    public wue b;
    public int c;
    public int d;
    public float e;

    public final void a(wf7 wf7Var) {
        int a;
        int i;
        this.a = wf7Var;
        if (wf7Var == null) {
            this.c = ave.u0(ave.u8, this.b);
            this.d = ave.u0(ave.m8, this.b);
            this.c = en2.f(this.e, this.c, 603979776);
            this.d = en2.f(this.e, this.d, -1);
            return;
        }
        int c = wf7Var.c(ave.I.o());
        int d = wf7Var.d(ave.I.o());
        wue wueVar = this.b;
        int f = en2.f(0.75f, d, c);
        if (pm.B(f) > 0.721f) {
            a = ave.u0(ave.p6, wueVar);
        } else {
            a = ave.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (pm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = en2.f(this.e, this.c, 603979776);
        this.d = en2.f(this.e, this.d, -1);
    }
}
