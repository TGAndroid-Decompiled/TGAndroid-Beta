package defpackage;
public final class qec implements u56, t56 {
    public final lfc a;
    public final db7 b;
    public final e31 c;
    public final kr2 d;

    public qec(lfc lfcVar, db7 db7Var, e31 e31Var, kr2 kr2Var) {
        this.a = lfcVar;
        this.b = db7Var;
        this.c = e31Var;
        this.d = kr2Var;
    }

    @Override
    public final void a(String str) {
        bm.f3(new q6b(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new d2b(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
