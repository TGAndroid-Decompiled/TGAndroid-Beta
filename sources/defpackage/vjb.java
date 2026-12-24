package defpackage;
public final class vjb extends ux4 {
    public final iha b;
    public final pl2 c;

    public vjb(pl2 pl2Var, iha ihaVar, iha ihaVar2) {
        super(ihaVar);
        this.c = pl2Var;
        this.b = ihaVar2;
    }

    @Override
    public final hha f(long j) {
        hha f = this.b.f(j);
        kha khaVar = f.a;
        long j2 = khaVar.a;
        long j3 = khaVar.b;
        long j4 = this.c.b;
        kha khaVar2 = new kha(j2, j3 + j4);
        kha khaVar3 = f.b;
        return new hha(khaVar2, new kha(khaVar3.a, khaVar3.b + j4));
    }
}
