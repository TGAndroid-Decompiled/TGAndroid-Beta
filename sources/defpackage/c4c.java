package defpackage;
public enum c4c extends g5c {
    public c4c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.k("--")) {
            q2cVar.n.s();
            q2cVar.c = g5c.i0;
        } else if (ul1Var.l("DOCTYPE")) {
            q2cVar.c = g5c.o0;
        } else if (ul1Var.k("[CDATA[")) {
            q2cVar.e();
            q2cVar.c = g5c.E0;
        } else {
            q2cVar.m(this);
            q2cVar.a(g5c.g0);
        }
    }
}
