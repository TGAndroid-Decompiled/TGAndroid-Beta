package defpackage;
public final class mec implements r56, q56 {
    public final hfc a;
    public final ab7 b;
    public final e31 c;
    public final kr2 d;

    public mec(hfc hfcVar, ab7 ab7Var, e31 e31Var, kr2 kr2Var) {
        this.a = hfcVar;
        this.b = ab7Var;
        this.c = e31Var;
        this.d = kr2Var;
    }

    @Override
    public final void a(String str) {
        bm.f3(new n6b(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new a2b(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
