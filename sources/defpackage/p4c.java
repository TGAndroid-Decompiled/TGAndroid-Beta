package defpackage;
public enum p4c extends a5c {
    public p4c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    v2c v2cVar = a5c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            k2cVar.m(this);
                            k2cVar.j();
                            return;
                        }
                        k2cVar.l(this);
                        k2cVar.j();
                        k2cVar.c = v2cVar;
                        return;
                    }
                    k2cVar.m(this);
                    k2cVar.j();
                    k2cVar.c = v2cVar;
                    return;
                }
                k2cVar.m(this);
                k2cVar.c = a5c.B0;
                return;
            }
            k2cVar.m(this);
            k2cVar.c = a5c.A0;
            return;
        }
        k2cVar.c = a5c.z0;
    }
}
