package defpackage;
public enum b9c extends t9c {
    public b9c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    o7c o7cVar = t9c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            d7cVar.m(this);
                            d7cVar.c = t9c.D0;
                            return;
                        }
                        d7cVar.l(this);
                        d7cVar.j();
                        d7cVar.c = o7cVar;
                        return;
                    }
                    d7cVar.m(this);
                    d7cVar.j();
                    d7cVar.c = o7cVar;
                    return;
                }
                d7cVar.m(this);
                d7cVar.c = t9c.v0;
                return;
            }
            d7cVar.m(this);
            d7cVar.c = t9c.u0;
            return;
        }
        d7cVar.c = t9c.t0;
    }
}
