package defpackage;
public enum ngc extends rhc {
    public ngc() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.k("--")) {
            bfcVar.n.s();
            bfcVar.c = rhc.l0;
        } else if (on1Var.l("DOCTYPE")) {
            bfcVar.c = rhc.r0;
        } else if (on1Var.k("[CDATA[")) {
            bfcVar.e();
            bfcVar.c = rhc.H0;
        } else {
            bfcVar.m(this);
            bfcVar.a(rhc.j0);
        }
    }
}
