package defpackage;
public enum o1c extends v1c {
    public o1c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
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
            fzbVar.j();
            fzbVar.c = qzbVar;
        }
    }
}
