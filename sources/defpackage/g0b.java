package defpackage;
public final class g0b {
    public vf7 a;
    public ysb b;
    public int c;
    public int d;
    public float e;

    public final void a(vf7 vf7Var) {
        int a;
        int i;
        this.a = vf7Var;
        if (vf7Var == null) {
            this.c = ctb.v0(ctb.A8, this.b);
            this.d = ctb.v0(ctb.s8, this.b);
            this.c = yn2.f(this.e, this.c, 603979776);
            this.d = yn2.f(this.e, this.d, -1);
            return;
        }
        int c = vf7Var.c(ctb.I.o());
        int d = vf7Var.d(ctb.I.o());
        ysb ysbVar = this.b;
        int f = yn2.f(0.75f, d, c);
        if (gl.B(f) > 0.721f) {
            a = ctb.v0(ctb.v6, ysbVar);
        } else {
            a = ctb.a(0.08f, -0.08f, f);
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
