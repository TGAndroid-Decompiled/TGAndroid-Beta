package defpackage;
public enum r0c extends v1c {
    public r0c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.k("--")) {
            fzbVar.n.s();
            fzbVar.c = v1c.i0;
        } else if (wk1Var.l("DOCTYPE")) {
            fzbVar.c = v1c.o0;
        } else if (wk1Var.k("[CDATA[")) {
            fzbVar.e();
            fzbVar.c = v1c.E0;
        } else {
            fzbVar.m(this);
            fzbVar.a(v1c.g0);
        }
    }
}
