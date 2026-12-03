package defpackage;
public final class eac implements a36, z26 {
    public final yac a;
    public final s87 b;
    public final t21 c;
    public final pq2 d;

    public eac(yac yacVar, s87 s87Var, t21 t21Var, pq2 pq2Var) {
        this.a = yacVar;
        this.b = s87Var;
        this.c = t21Var;
        this.d = pq2Var;
    }

    @Override
    public final void a(String str) {
        ol.d3(new l2b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void l(Exception exc) {
        ol.d3(new zxa(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
