package defpackage;
public enum e1c extends x1c {
    public e1c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        szb szbVar = x1c.a;
        if (j) {
            hzbVar.l(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        } else if (wk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            wk1Var.a();
        } else if (wk1Var.m('>')) {
            hzbVar.j();
            hzbVar.a(szbVar);
        } else if (wk1Var.l("PUBLIC")) {
            hzbVar.c = x1c.s0;
        } else if (wk1Var.l("SYSTEM")) {
            hzbVar.c = x1c.y0;
        } else {
            hzbVar.m(this);
            hzbVar.a(x1c.D0);
        }
    }
}
