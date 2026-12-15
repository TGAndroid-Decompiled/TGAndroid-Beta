package defpackage;
public enum f6c extends e7c {
    public f6c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        d4c d4cVar = o4cVar.n;
        char d = ul1Var.d();
        d6c d6cVar = e7c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    z4c z4cVar = e7c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            o4cVar.m(this);
                            StringBuilder sb = d4cVar.e;
                            sb.append("--");
                            sb.append(d);
                            o4cVar.c = d6cVar;
                            return;
                        }
                        o4cVar.l(this);
                        o4cVar.i();
                        o4cVar.c = z4cVar;
                        return;
                    }
                    o4cVar.i();
                    o4cVar.c = z4cVar;
                    return;
                }
                o4cVar.m(this);
                d4cVar.e.append('-');
                return;
            }
            o4cVar.m(this);
            o4cVar.c = e7c.n0;
            return;
        }
        o4cVar.m(this);
        StringBuilder sb2 = d4cVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        o4cVar.c = d6cVar;
    }
}
