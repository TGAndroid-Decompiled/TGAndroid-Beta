package defpackage;
public final class l7b extends yr4 {
    public final s5a b;
    public final oi2 c;

    public l7b(oi2 oi2Var, s5a s5aVar, s5a s5aVar2) {
        super(s5aVar);
        this.c = oi2Var;
        this.b = s5aVar2;
    }

    @Override
    public final r5a e(long j) {
        r5a e = this.b.e(j);
        u5a u5aVar = e.a;
        long j2 = u5aVar.a;
        long j3 = u5aVar.b;
        long j4 = this.c.b;
        u5a u5aVar2 = new u5a(j2, j3 + j4);
        u5a u5aVar3 = e.b;
        return new r5a(u5aVar2, new u5a(u5aVar3.a, u5aVar3.b + j4));
    }
}
