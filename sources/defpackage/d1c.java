package defpackage;
public enum d1c extends v1c {
    public d1c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    qzb qzbVar = v1c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            fzbVar.m(this);
                            fzbVar.c = v1c.D0;
                            return;
                        }
                        fzbVar.l(this);
                        fzbVar.j();
                        fzbVar.c = qzbVar;
                        return;
                    }
                    fzbVar.m(this);
                    fzbVar.j();
                    fzbVar.c = qzbVar;
                    return;
                }
                fzbVar.m(this);
                fzbVar.c = v1c.v0;
                return;
            }
            fzbVar.m(this);
            fzbVar.c = v1c.u0;
            return;
        }
        fzbVar.c = v1c.t0;
    }
}
