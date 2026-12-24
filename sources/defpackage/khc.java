package defpackage;
public final class khc implements g66, f66 {
    public final bic a;
    public final fc7 b;
    public final long c;
    public final int d;

    public khc(bic bicVar, fc7 fc7Var, long j, int i) {
        this.a = bicVar;
        this.b = fc7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        bm.g3(new ghc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        bm.g3(new kf7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
