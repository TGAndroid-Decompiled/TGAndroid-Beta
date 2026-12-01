package defpackage;
public enum a1c extends s1c {
    public a1c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    nzb nzbVar = s1c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            czbVar.m(this);
                            czbVar.c = s1c.D0;
                            return;
                        }
                        czbVar.l(this);
                        czbVar.j();
                        czbVar.c = nzbVar;
                        return;
                    }
                    czbVar.m(this);
                    czbVar.j();
                    czbVar.c = nzbVar;
                    return;
                }
                czbVar.m(this);
                czbVar.c = s1c.v0;
                return;
            }
            czbVar.m(this);
            czbVar.c = s1c.u0;
            return;
        }
        czbVar.c = s1c.t0;
    }
}
