package defpackage;
public enum oue extends wue {
    public oue() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        xre xreVar = gseVar.m;
        char d = yl1Var.d();
        if (d != 0) {
            if (d != '\'') {
                rse rseVar = wue.a;
                if (d != '>') {
                    if (d != 65535) {
                        xreVar.g.append(d);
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
            gseVar.c = wue.F0;
            return;
        }
        gseVar.m(this);
        xreVar.g.append((char) 65533);
    }
}
