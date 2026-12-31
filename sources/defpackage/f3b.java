package defpackage;
public final class f3b extends cr4 {
    public final a3a b;
    public final hh2 c;

    public f3b(hh2 hh2Var, a3a a3aVar, a3a a3aVar2) {
        super(a3aVar);
        this.c = hh2Var;
        this.b = a3aVar2;
    }

    @Override
    public final z2a f(long j) {
        z2a f = this.b.f(j);
        c3a c3aVar = f.a;
        long j2 = c3aVar.a;
        long j3 = c3aVar.b;
        long j4 = this.c.b;
        c3a c3aVar2 = new c3a(j2, j3 + j4);
        c3a c3aVar3 = f.b;
        return new z2a(c3aVar2, new c3a(c3aVar3.a, c3aVar3.b + j4));
    }
}
