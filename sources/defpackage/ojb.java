package defpackage;
public final class ojb extends ox4 {
    public final aha b;
    public final gl2 c;

    public ojb(gl2 gl2Var, aha ahaVar, aha ahaVar2) {
        super(ahaVar);
        this.c = gl2Var;
        this.b = ahaVar2;
    }

    @Override
    public final zga e(long j) {
        zga e = this.b.e(j);
        cha chaVar = e.a;
        long j2 = chaVar.a;
        long j3 = chaVar.b;
        long j4 = this.c.b;
        cha chaVar2 = new cha(j2, j3 + j4);
        cha chaVar3 = e.b;
        return new zga(chaVar2, new cha(chaVar3.a, chaVar3.b + j4));
    }
}
