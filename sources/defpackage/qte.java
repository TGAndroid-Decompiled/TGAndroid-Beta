package defpackage;
public enum qte extends wue {
    public qte() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        rse rseVar = wue.a;
        if (d != '>') {
            if (d != 65535) {
                gseVar.m(this);
                yl1Var.q();
                gseVar.c = wue.a0;
                return;
            }
            gseVar.l(this);
            gseVar.c = rseVar;
            return;
        }
        gseVar.i.l = true;
        gseVar.k();
        gseVar.c = rseVar;
    }
}
