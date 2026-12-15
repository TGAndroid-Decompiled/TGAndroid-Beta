package defpackage;
public final class fec implements p56, o56 {
    public final afc a;
    public final xa7 b;
    public final e31 c;
    public final kr2 d;

    public fec(afc afcVar, xa7 xa7Var, e31 e31Var, kr2 kr2Var) {
        this.a = afcVar;
        this.b = xa7Var;
        this.c = e31Var;
        this.d = kr2Var;
    }

    @Override
    public final void a(String str) {
        bm.f3(new k6b(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new x1b(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
