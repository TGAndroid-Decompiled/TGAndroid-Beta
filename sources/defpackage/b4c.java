package defpackage;
public enum b4c extends m4c {
    public b4c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    h2c h2cVar = m4c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            w1cVar.m(this);
                            w1cVar.j();
                            return;
                        }
                        w1cVar.l(this);
                        w1cVar.j();
                        w1cVar.c = h2cVar;
                        return;
                    }
                    w1cVar.m(this);
                    w1cVar.j();
                    w1cVar.c = h2cVar;
                    return;
                }
                w1cVar.m(this);
                w1cVar.c = m4c.B0;
                return;
            }
            w1cVar.m(this);
            w1cVar.c = m4c.A0;
            return;
        }
        w1cVar.c = m4c.z0;
    }
}
