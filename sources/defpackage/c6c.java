package defpackage;
public enum c6c extends e7c {
    public c6c() {
        super("CommentStartDash", 45);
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
                        d4cVar.e.append(d);
                        o4cVar.c = d6cVar;
                        return;
                    }
                    o4cVar.l(this);
                    o4cVar.i();
                    o4cVar.c = z4cVar;
                    return;
                }
                o4cVar.m(this);
                o4cVar.i();
                o4cVar.c = z4cVar;
                return;
            }
            o4cVar.c = e7c.j0;
            return;
        }
        o4cVar.m(this);
        d4cVar.e.append((char) 65533);
        o4cVar.c = d6cVar;
    }
}
