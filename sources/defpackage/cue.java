package defpackage;
public enum cue extends wue {
    public cue() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        xre xreVar = gseVar.m;
        if (yl1Var.o()) {
            xreVar.e.append(yl1Var.e());
            return;
        }
        char d = yl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                rse rseVar = wue.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            xreVar.e.append(d);
                            return;
                        }
                    } else {
                        gseVar.l(this);
                        gseVar.j();
                        gseVar.c = rseVar;
                        return;
                    }
                } else {
                    gseVar.j();
                    gseVar.c = rseVar;
                    return;
                }
            }
            gseVar.c = wue.u0;
            return;
        }
        gseVar.m(this);
        xreVar.e.append((char) 65533);
    }
}
