package defpackage;
public enum p6c extends a7c {
    public p6c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    v4c v4cVar = a7c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            k4cVar.m(this);
                            k4cVar.j();
                            return;
                        }
                        k4cVar.l(this);
                        k4cVar.j();
                        k4cVar.c = v4cVar;
                        return;
                    }
                    k4cVar.m(this);
                    k4cVar.j();
                    k4cVar.c = v4cVar;
                    return;
                }
                k4cVar.m(this);
                k4cVar.c = a7c.B0;
                return;
            }
            k4cVar.m(this);
            k4cVar.c = a7c.A0;
            return;
        }
        k4cVar.c = a7c.z0;
    }
}
