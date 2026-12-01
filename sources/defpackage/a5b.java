package defpackage;
public final class a5b extends vq4 {
    public final q3a b;
    public final bi2 c;

    public a5b(bi2 bi2Var, q3a q3aVar, q3a q3aVar2) {
        super(q3aVar);
        this.c = bi2Var;
        this.b = q3aVar2;
    }

    @Override
    public final p3a e(long j) {
        p3a e = this.b.e(j);
        s3a s3aVar = e.a;
        long j2 = s3aVar.a;
        long j3 = s3aVar.b;
        long j4 = this.c.b;
        s3a s3aVar2 = new s3a(j2, j3 + j4);
        s3a s3aVar3 = e.b;
        return new p3a(s3aVar2, new s3a(s3aVar3.a, s3aVar3.b + j4));
    }
}
