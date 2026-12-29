package defpackage;
public enum eue extends wue {
    public eue() {
        super("AfterDoctypePublicKeyword", 54);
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
                    gseVar.m(this);
                    gseVar.j();
                    gseVar.c = rseVar;
                    return;
                }
                gseVar.m(this);
                gseVar.c = wue.y0;
                return;
            }
            gseVar.m(this);
            gseVar.c = wue.x0;
            return;
        }
        gseVar.c = wue.w0;
    }
}
