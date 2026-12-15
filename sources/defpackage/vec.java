package defpackage;
public final class vec implements u56, t56 {
    public final lfc a;
    public final db7 b;
    public final long c;
    public final int d;

    public vec(lfc lfcVar, db7 db7Var, long j, int i) {
        this.a = lfcVar;
        this.b = db7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        bm.f3(new rec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new je7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
