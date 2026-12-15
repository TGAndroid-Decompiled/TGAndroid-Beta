package defpackage;
public enum t5c extends t6c {
    public t5c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        s3c s3cVar = d4cVar.n;
        char d = ul1Var.d();
        s5c s5cVar = t6c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = s3cVar.e;
                    sb.append('-');
                    sb.append(d);
                    d4cVar.c = s5cVar;
                    return;
                }
                d4cVar.l(this);
                d4cVar.i();
                d4cVar.c = t6c.a;
                return;
            }
            d4cVar.c = t6c.m0;
            return;
        }
        d4cVar.m(this);
        StringBuilder sb2 = s3cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        d4cVar.c = s5cVar;
    }
}
