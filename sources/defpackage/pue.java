package defpackage;
public enum pue extends wue {
    public pue() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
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
        }
    }
}
