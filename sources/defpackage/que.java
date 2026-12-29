package defpackage;
public enum que extends wue {
    public que() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        rse rseVar = wue.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            gseVar.j();
            gseVar.c = rseVar;
            return;
        }
        gseVar.j();
        gseVar.c = rseVar;
    }
}
