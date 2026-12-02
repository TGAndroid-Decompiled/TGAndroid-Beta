package defpackage;
public final class kac implements b36, a36 {
    public final zac a;
    public final t87 b;
    public final long c;
    public final int d;

    public kac(zac zacVar, t87 t87Var, long j, int i) {
        this.a = zacVar;
        this.b = t87Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        ol.d3(new gac(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        ol.d3(new ub7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
