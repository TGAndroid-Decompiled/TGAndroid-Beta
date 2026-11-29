package defpackage;
public enum oyb extends szb {
    public oyb() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.k("--")) {
            cxbVar.n.s();
            cxbVar.c = szb.i0;
        } else if (il1Var.l("DOCTYPE")) {
            cxbVar.c = szb.o0;
        } else if (il1Var.k("[CDATA[")) {
            cxbVar.e();
            cxbVar.c = szb.E0;
        } else {
            cxbVar.m(this);
            cxbVar.a(szb.g0);
        }
    }
}
