package defpackage;
public enum pte extends wue {
    public pte() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        hte hteVar = wue.a0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                rse rseVar = wue.a;
                if (d != '>') {
                    if (d != 65535) {
                        gseVar.m(this);
                        yl1Var.q();
                        gseVar.c = hteVar;
                        return;
                    }
                    gseVar.l(this);
                    gseVar.c = rseVar;
                    return;
                }
                gseVar.k();
                gseVar.c = rseVar;
                return;
            }
            gseVar.c = wue.i0;
            return;
        }
        gseVar.c = hteVar;
    }
}
