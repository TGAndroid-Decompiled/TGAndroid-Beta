package defpackage;
public enum hue extends wue {
    public hue() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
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
                        xreVar.f.append(d);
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
            gseVar.c = wue.z0;
            return;
        }
        gseVar.m(this);
        xreVar.f.append((char) 65533);
    }
}
