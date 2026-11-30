package defpackage;
public final class t2b extends up4 {
    public final k1a b;
    public final hh2 c;

    public t2b(hh2 hh2Var, k1a k1aVar, k1a k1aVar2) {
        super(k1aVar);
        this.c = hh2Var;
        this.b = k1aVar2;
    }

    @Override
    public final j1a e(long j) {
        j1a e = this.b.e(j);
        m1a m1aVar = e.a;
        long j2 = m1aVar.a;
        long j3 = m1aVar.b;
        long j4 = this.c.b;
        m1a m1aVar2 = new m1a(j2, j3 + j4);
        m1a m1aVar3 = e.b;
        return new j1a(m1aVar2, new m1a(m1aVar3.a, m1aVar3.b + j4));
    }
}
