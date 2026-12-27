package defpackage;
public enum qzd extends u0e {
    public qzd() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.k("--")) {
            eydVar.n.s();
            eydVar.c = u0e.l0;
        } else if (in1Var.l("DOCTYPE")) {
            eydVar.c = u0e.r0;
        } else if (in1Var.k("[CDATA[")) {
            eydVar.e();
            eydVar.c = u0e.H0;
        } else {
            eydVar.m(this);
            eydVar.a(u0e.j0);
        }
    }
}
