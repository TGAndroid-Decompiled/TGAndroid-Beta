package defpackage;
public final class q8b extends gs4 {
    public final w6a b;
    public final xi2 c;

    public q8b(xi2 xi2Var, w6a w6aVar, w6a w6aVar2) {
        super(w6aVar);
        this.c = xi2Var;
        this.b = w6aVar2;
    }

    @Override
    public final v6a f(long j) {
        v6a f = this.b.f(j);
        y6a y6aVar = f.a;
        long j2 = y6aVar.a;
        long j3 = y6aVar.b;
        long j4 = this.c.b;
        y6a y6aVar2 = new y6a(j2, j3 + j4);
        y6a y6aVar3 = f.b;
        return new v6a(y6aVar2, new y6a(y6aVar3.a, y6aVar3.b + j4));
    }
}
