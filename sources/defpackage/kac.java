package defpackage;
public final class kac implements c36, b36 {
    public final zac a;
    public final u87 b;
    public final long c;
    public final int d;

    public kac(zac zacVar, u87 u87Var, long j, int i) {
        this.a = zacVar;
        this.b = u87Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        pl.e3(new gac(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        pl.e3(new ub7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
