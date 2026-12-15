package defpackage;
public final class oec implements s56, r56 {
    public final jfc a;
    public final bb7 b;
    public final e31 c;
    public final kr2 d;

    public oec(jfc jfcVar, bb7 bb7Var, e31 e31Var, kr2 kr2Var) {
        this.a = jfcVar;
        this.b = bb7Var;
        this.c = e31Var;
        this.d = kr2Var;
    }

    @Override
    public final void a(String str) {
        bm.f3(new o6b(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new b2b(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
