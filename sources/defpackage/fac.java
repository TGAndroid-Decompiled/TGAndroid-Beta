package defpackage;
public final class fac implements c36, b36 {
    public final zac a;
    public final u87 b;
    public final u21 c;
    public final qq2 d;

    public fac(zac zacVar, u87 u87Var, u21 u21Var, qq2 qq2Var) {
        this.a = zacVar;
        this.b = u87Var;
        this.c = u21Var;
        this.d = qq2Var;
    }

    @Override
    public final void a(String str) {
        pl.e3(new m2b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void l(Exception exc) {
        pl.e3(new aya(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
