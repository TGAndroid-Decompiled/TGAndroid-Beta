package defpackage;
public enum r3c extends f4c {
    public r3c() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    a2c a2cVar = f4c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            p1cVar.m(this);
                            p1cVar.c = f4c.D0;
                            return;
                        }
                        p1cVar.l(this);
                        p1cVar.j();
                        p1cVar.c = a2cVar;
                        return;
                    }
                    p1cVar.j();
                    p1cVar.c = a2cVar;
                    return;
                }
                p1cVar.m(this);
                p1cVar.c = f4c.B0;
                return;
            }
            p1cVar.m(this);
            p1cVar.c = f4c.A0;
            return;
        }
        p1cVar.c = f4c.x0;
    }
}
