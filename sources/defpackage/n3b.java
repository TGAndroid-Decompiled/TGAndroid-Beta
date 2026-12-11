package defpackage;
public final class n3b {
    public ai7 a;
    public ewb b;
    public int c;
    public int d;
    public float e;

    public final void a(ai7 ai7Var) {
        int a;
        int i;
        this.a = ai7Var;
        if (ai7Var == null) {
            this.c = jwb.w0(jwb.A8, this.b);
            this.d = jwb.w0(jwb.s8, this.b);
            this.c = vo2.f(this.e, this.c, 603979776);
            this.d = vo2.f(this.e, this.d, -1);
            return;
        }
        int c = ai7Var.c(jwb.I.o());
        int d = ai7Var.d(jwb.I.o());
        ewb ewbVar = this.b;
        int f = vo2.f(0.75f, d, c);
        if (am.B(f) > 0.721f) {
            a = jwb.w0(jwb.v6, ewbVar);
        } else {
            a = jwb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (am.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = vo2.f(this.e, this.c, 603979776);
        this.d = vo2.f(this.e, this.d, -1);
    }
}
