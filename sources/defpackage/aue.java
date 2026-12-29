package defpackage;
public enum aue extends wue {
    public aue() {
        super("Doctype", 50);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        bue bueVar = wue.s0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    gseVar.m(this);
                    gseVar.c = bueVar;
                    return;
                }
                gseVar.l(this);
            }
            gseVar.m(this);
            gseVar.m.s();
            gseVar.j();
            gseVar.c = wue.a;
            return;
        }
        gseVar.c = bueVar;
    }
}
