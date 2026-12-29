package defpackage;
public enum ste extends wue {
    public ste() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.k("--")) {
            gseVar.n.s();
            gseVar.c = wue.l0;
        } else if (yl1Var.l("DOCTYPE")) {
            gseVar.c = wue.r0;
        } else if (yl1Var.k("[CDATA[")) {
            gseVar.e();
            gseVar.c = wue.H0;
        } else {
            gseVar.m(this);
            gseVar.a(wue.j0);
        }
    }
}
