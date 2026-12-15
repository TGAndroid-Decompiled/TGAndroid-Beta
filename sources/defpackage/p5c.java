package defpackage;
public enum p5c extends t6c {
    public p5c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.k("--")) {
            d4cVar.n.s();
            d4cVar.c = t6c.i0;
        } else if (ul1Var.l("DOCTYPE")) {
            d4cVar.c = t6c.o0;
        } else if (ul1Var.k("[CDATA[")) {
            d4cVar.e();
            d4cVar.c = t6c.E0;
        } else {
            d4cVar.m(this);
            d4cVar.a(t6c.g0);
        }
    }
}
