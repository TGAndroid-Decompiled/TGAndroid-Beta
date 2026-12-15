package defpackage;
public enum k6c extends c7c {
    public k6c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    x4c x4cVar = c7c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            m4cVar.m(this);
                            m4cVar.c = c7c.D0;
                            return;
                        }
                        m4cVar.l(this);
                        m4cVar.j();
                        m4cVar.c = x4cVar;
                        return;
                    }
                    m4cVar.m(this);
                    m4cVar.j();
                    m4cVar.c = x4cVar;
                    return;
                }
                m4cVar.m(this);
                m4cVar.c = c7c.v0;
                return;
            }
            m4cVar.m(this);
            m4cVar.c = c7c.u0;
            return;
        }
        m4cVar.c = c7c.t0;
    }
}
