package defpackage;
public enum f1c extends x1c {
    public f1c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    szb szbVar = x1c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            hzbVar.m(this);
                            hzbVar.c = x1c.D0;
                            return;
                        }
                        hzbVar.l(this);
                        hzbVar.j();
                        hzbVar.c = szbVar;
                        return;
                    }
                    hzbVar.m(this);
                    hzbVar.j();
                    hzbVar.c = szbVar;
                    return;
                }
                hzbVar.m(this);
                hzbVar.c = x1c.v0;
                return;
            }
            hzbVar.m(this);
            hzbVar.c = x1c.u0;
            return;
        }
        hzbVar.c = x1c.t0;
    }
}
