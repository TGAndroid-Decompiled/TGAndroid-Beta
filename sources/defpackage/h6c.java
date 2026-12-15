package defpackage;
public enum h6c extends e7c {
    public h6c() {
        super("CommentEndBang", 49);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        d4c d4cVar = o4cVar.n;
        char d = ul1Var.d();
        d6c d6cVar = e7c.k0;
        if (d != 0) {
            if (d != '-') {
                z4c z4cVar = e7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        StringBuilder sb = d4cVar.e;
                        sb.append("--!");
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
            d4cVar.e.append("--!");
            o4cVar.c = e7c.l0;
            return;
        }
        o4cVar.m(this);
        StringBuilder sb2 = d4cVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        o4cVar.c = d6cVar;
    }
}
