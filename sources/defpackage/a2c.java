package defpackage;
public enum a2c extends q2c {
    public a2c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        rzb rzbVar = a0cVar.m;
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                l0c l0cVar = q2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        rzbVar.f.append(d);
                        return;
                    }
                    a0cVar.l(this);
                    a0cVar.j();
                    a0cVar.c = l0cVar;
                    return;
                }
                a0cVar.m(this);
                a0cVar.j();
                a0cVar.c = l0cVar;
                return;
            }
            a0cVar.c = q2c.w0;
            return;
        }
        a0cVar.m(this);
        rzbVar.f.append((char) 65533);
    }
}
