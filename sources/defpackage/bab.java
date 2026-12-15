package defpackage;
public final class bab extends ts4 {
    public final x7a b;
    public final jj2 c;

    public bab(jj2 jj2Var, x7a x7aVar, x7a x7aVar2) {
        super(x7aVar);
        this.c = jj2Var;
        this.b = x7aVar2;
    }

    @Override
    public final w7a f(long j) {
        w7a f = this.b.f(j);
        z7a z7aVar = f.a;
        long j2 = z7aVar.a;
        long j3 = z7aVar.b;
        long j4 = this.c.b;
        z7a z7aVar2 = new z7a(j2, j3 + j4);
        z7a z7aVar3 = f.b;
        return new w7a(z7aVar2, new z7a(z7aVar3.a, z7aVar3.b + j4));
    }
}
