package defpackage;
public enum r8c extends t9c {
    public r8c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char d = rl1Var.d();
        s8c s8cVar = t9c.k0;
        if (d != 0) {
            if (d != '-') {
                o7c o7cVar = t9c.a;
                if (d != '>') {
                    if (d != 65535) {
                        t6cVar.e.append(d);
                        d7cVar.c = s8cVar;
                        return;
                    }
                    d7cVar.l(this);
                    d7cVar.i();
                    d7cVar.c = o7cVar;
                    return;
                }
                d7cVar.m(this);
                d7cVar.i();
                d7cVar.c = o7cVar;
                return;
            }
            d7cVar.c = t9c.j0;
            return;
        }
        d7cVar.m(this);
        t6cVar.e.append((char) 65533);
        d7cVar.c = s8cVar;
    }
}
