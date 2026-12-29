package defpackage;
public enum iue extends wue {
    public iue() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    rse rseVar = wue.a;
                    if (d != '>') {
                        if (d != 65535) {
                            gseVar.m(this);
                            gseVar.c = wue.G0;
                            return;
                        }
                        gseVar.l(this);
                        gseVar.j();
                        gseVar.c = rseVar;
                        return;
                    }
                    gseVar.j();
                    gseVar.c = rseVar;
                    return;
                }
                gseVar.m(this);
                gseVar.c = wue.E0;
                return;
            }
            gseVar.m(this);
            gseVar.c = wue.D0;
            return;
        }
        gseVar.c = wue.A0;
    }
}
