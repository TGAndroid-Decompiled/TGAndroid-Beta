package defpackage;
public enum q1c extends x1c {
    public q1c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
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
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
