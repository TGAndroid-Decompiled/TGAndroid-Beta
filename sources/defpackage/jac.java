package defpackage;
public final class jac implements a36, z26 {
    public final yac a;
    public final s87 b;
    public final long c;
    public final int d;

    public jac(yac yacVar, s87 s87Var, long j, int i) {
        this.a = yacVar;
        this.b = s87Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        ol.d3(new fac(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        ol.d3(new tb7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
