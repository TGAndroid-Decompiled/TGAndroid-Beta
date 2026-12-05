package defpackage;
public enum p3c extends f4c {
    public p3c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        g1c g1cVar = p1cVar.m;
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                a2c a2cVar = f4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        g1cVar.f.append(d);
                        return;
                    }
                    p1cVar.l(this);
                    p1cVar.j();
                    p1cVar.c = a2cVar;
                    return;
                }
                p1cVar.m(this);
                p1cVar.j();
                p1cVar.c = a2cVar;
                return;
            }
            p1cVar.c = f4c.w0;
            return;
        }
        p1cVar.m(this);
        g1cVar.f.append((char) 65533);
    }
}
