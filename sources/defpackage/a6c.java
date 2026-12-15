package defpackage;
public enum a6c extends e7c {
    public a6c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.k("--")) {
            o4cVar.n.s();
            o4cVar.c = e7c.i0;
        } else if (ul1Var.l("DOCTYPE")) {
            o4cVar.c = e7c.o0;
        } else if (ul1Var.k("[CDATA[")) {
            o4cVar.e();
            o4cVar.c = e7c.E0;
        } else {
            o4cVar.m(this);
            o4cVar.a(e7c.g0);
        }
    }
}
