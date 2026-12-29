package defpackage;
public final class dab extends qt4 {
    public final b9a b;
    public final ui2 c;

    public dab(ui2 ui2Var, b9a b9aVar, b9a b9aVar2) {
        super(b9aVar);
        this.c = ui2Var;
        this.b = b9aVar2;
    }

    @Override
    public final a9a f(long j) {
        a9a f = this.b.f(j);
        d9a d9aVar = f.a;
        long j2 = d9aVar.a;
        long j3 = d9aVar.b;
        long j4 = this.c.b;
        d9a d9aVar2 = new d9a(j2, j3 + j4);
        d9a d9aVar3 = f.b;
        return new a9a(d9aVar2, new d9a(d9aVar3.a, d9aVar3.b + j4));
    }
}
