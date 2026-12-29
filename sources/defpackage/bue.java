package defpackage;
public enum bue extends wue {
    public bue() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        xre xreVar = gseVar.m;
        boolean o = yl1Var.o();
        cue cueVar = wue.t0;
        if (o) {
            xreVar.s();
            gseVar.c = cueVar;
            return;
        }
        char d = yl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        xreVar.s();
                        xreVar.e.append(d);
                        gseVar.c = cueVar;
                        return;
                    }
                    return;
                }
                gseVar.l(this);
                xreVar.s();
                gseVar.j();
                gseVar.c = wue.a;
                return;
            }
            return;
        }
        gseVar.m(this);
        xreVar.s();
        xreVar.e.append((char) 65533);
        gseVar.c = cueVar;
    }
}
