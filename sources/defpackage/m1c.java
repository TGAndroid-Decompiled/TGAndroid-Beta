package defpackage;
public enum m1c extends x1c {
    public m1c() {
        super("AfterDoctypeSystemKeyword", 60);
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
                            hzbVar.j();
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
                hzbVar.c = x1c.B0;
                return;
            }
            hzbVar.m(this);
            hzbVar.c = x1c.A0;
            return;
        }
        hzbVar.c = x1c.z0;
    }
}
