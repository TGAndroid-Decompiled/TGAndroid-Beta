package defpackage;
public enum u5c extends t6c {
    public u5c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        s3c s3cVar = d4cVar.n;
        char d = ul1Var.d();
        s5c s5cVar = t6c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    o4c o4cVar = t6c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            d4cVar.m(this);
                            StringBuilder sb = s3cVar.e;
                            sb.append("--");
                            sb.append(d);
                            d4cVar.c = s5cVar;
                            return;
                        }
                        d4cVar.l(this);
                        d4cVar.i();
                        d4cVar.c = o4cVar;
                        return;
                    }
                    d4cVar.i();
                    d4cVar.c = o4cVar;
                    return;
                }
                d4cVar.m(this);
                s3cVar.e.append('-');
                return;
            }
            d4cVar.m(this);
            d4cVar.c = t6c.n0;
            return;
        }
        d4cVar.m(this);
        StringBuilder sb2 = s3cVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        d4cVar.c = s5cVar;
    }
}
