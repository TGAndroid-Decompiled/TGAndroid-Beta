package defpackage;
public enum c1c extends v1c {
    public c1c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        qzb qzbVar = v1c.a;
        if (j) {
            fzbVar.l(this);
            fzbVar.j();
            fzbVar.c = qzbVar;
        } else if (wk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            wk1Var.a();
        } else if (wk1Var.m('>')) {
            fzbVar.j();
            fzbVar.a(qzbVar);
        } else if (wk1Var.l("PUBLIC")) {
            fzbVar.c = v1c.s0;
        } else if (wk1Var.l("SYSTEM")) {
            fzbVar.c = v1c.y0;
        } else {
            fzbVar.m(this);
            fzbVar.a(v1c.D0);
        }
    }
}
