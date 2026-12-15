package defpackage;
public enum b6c extends t6c {
    public b6c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    o4c o4cVar = t6c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            d4cVar.m(this);
                            d4cVar.c = t6c.D0;
                            return;
                        }
                        d4cVar.l(this);
                        d4cVar.j();
                        d4cVar.c = o4cVar;
                        return;
                    }
                    d4cVar.m(this);
                    d4cVar.j();
                    d4cVar.c = o4cVar;
                    return;
                }
                d4cVar.m(this);
                d4cVar.c = t6c.v0;
                return;
            }
            d4cVar.m(this);
            d4cVar.c = t6c.u0;
            return;
        }
        d4cVar.c = t6c.t0;
    }
}
