package defpackage;
public final class d0b {
    public vf7 a;
    public vsb b;
    public int c;
    public int d;
    public float e;

    public final void a(vf7 vf7Var) {
        int a;
        int i;
        this.a = vf7Var;
        if (vf7Var == null) {
            this.c = zsb.v0(zsb.A8, this.b);
            this.d = zsb.v0(zsb.s8, this.b);
            this.c = yn2.f(this.e, this.c, 603979776);
            this.d = yn2.f(this.e, this.d, -1);
            return;
        }
        int c = vf7Var.c(zsb.I.o());
        int d = vf7Var.d(zsb.I.o());
        vsb vsbVar = this.b;
        int f = yn2.f(0.75f, d, c);
        if (gl.B(f) > 0.721f) {
            a = zsb.v0(zsb.v6, vsbVar);
        } else {
            a = zsb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (gl.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = yn2.f(this.e, this.c, 603979776);
        this.d = yn2.f(this.e, this.d, -1);
    }
}
