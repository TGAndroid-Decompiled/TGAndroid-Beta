package defpackage;
public enum i3c extends m4c {
    public i3c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.k("--")) {
            w1cVar.n.s();
            w1cVar.c = m4c.i0;
        } else if (pl1Var.l("DOCTYPE")) {
            w1cVar.c = m4c.o0;
        } else if (pl1Var.k("[CDATA[")) {
            w1cVar.e();
            w1cVar.c = m4c.E0;
        } else {
            w1cVar.m(this);
            w1cVar.a(m4c.g0);
        }
    }
}
