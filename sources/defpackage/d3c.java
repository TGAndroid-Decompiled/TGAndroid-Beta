package defpackage;
public enum d3c extends f4c {
    public d3c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        f1c f1cVar = p1cVar.n;
        char d = jl1Var.d();
        e3c e3cVar = f4c.k0;
        if (d != 0) {
            if (d != '-') {
                a2c a2cVar = f4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        f1cVar.e.append(d);
                        p1cVar.c = e3cVar;
                        return;
                    }
                    p1cVar.l(this);
                    p1cVar.i();
                    p1cVar.c = a2cVar;
                    return;
                }
                p1cVar.m(this);
                p1cVar.i();
                p1cVar.c = a2cVar;
                return;
            }
            p1cVar.c = f4c.j0;
            return;
        }
        p1cVar.m(this);
        f1cVar.e.append((char) 65533);
        p1cVar.c = e3cVar;
    }
}
