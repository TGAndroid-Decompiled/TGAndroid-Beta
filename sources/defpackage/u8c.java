package defpackage;
public enum u8c extends t9c {
    public u8c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char d = rl1Var.d();
        s8c s8cVar = t9c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    o7c o7cVar = t9c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            d7cVar.m(this);
                            StringBuilder sb = t6cVar.e;
                            sb.append("--");
                            sb.append(d);
                            d7cVar.c = s8cVar;
                            return;
                        }
                        d7cVar.l(this);
                        d7cVar.i();
                        d7cVar.c = o7cVar;
                        return;
                    }
                    d7cVar.i();
                    d7cVar.c = o7cVar;
                    return;
                }
                d7cVar.m(this);
                t6cVar.e.append('-');
                return;
            }
            d7cVar.m(this);
            d7cVar.c = t9c.n0;
            return;
        }
        d7cVar.m(this);
        StringBuilder sb2 = t6cVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        d7cVar.c = s8cVar;
    }
}
