package defpackage;
public enum t0c extends x1c {
    public t0c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.k("--")) {
            hzbVar.n.s();
            hzbVar.c = x1c.i0;
        } else if (wk1Var.l("DOCTYPE")) {
            hzbVar.c = x1c.o0;
        } else if (wk1Var.k("[CDATA[")) {
            hzbVar.e();
            hzbVar.c = x1c.E0;
        } else {
            hzbVar.m(this);
            hzbVar.a(x1c.g0);
        }
    }
}
