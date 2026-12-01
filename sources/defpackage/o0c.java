package defpackage;
public enum o0c extends s1c {
    public o0c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.k("--")) {
            czbVar.n.s();
            czbVar.c = s1c.i0;
        } else if (wk1Var.l("DOCTYPE")) {
            czbVar.c = s1c.o0;
        } else if (wk1Var.k("[CDATA[")) {
            czbVar.e();
            czbVar.c = s1c.E0;
        } else {
            czbVar.m(this);
            czbVar.a(s1c.g0);
        }
    }
}
