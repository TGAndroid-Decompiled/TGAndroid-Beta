package defpackage;
public final class eab extends us4 {
    public final a8a b;
    public final jj2 c;

    public eab(jj2 jj2Var, a8a a8aVar, a8a a8aVar2) {
        super(a8aVar);
        this.c = jj2Var;
        this.b = a8aVar2;
    }

    @Override
    public final z7a f(long j) {
        z7a f = this.b.f(j);
        c8a c8aVar = f.a;
        long j2 = c8aVar.a;
        long j3 = c8aVar.b;
        long j4 = this.c.b;
        c8a c8aVar2 = new c8a(j2, j3 + j4);
        c8a c8aVar3 = f.b;
        return new z7a(c8aVar2, new c8a(c8aVar3.a, c8aVar3.b + j4));
    }
}
