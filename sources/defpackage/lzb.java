package defpackage;
public enum lzb extends p0c {
    public lzb() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.k("--")) {
            zxbVar.n.s();
            zxbVar.c = p0c.i0;
        } else if (kk1Var.l("DOCTYPE")) {
            zxbVar.c = p0c.o0;
        } else if (kk1Var.k("[CDATA[")) {
            zxbVar.e();
            zxbVar.c = p0c.E0;
        } else {
            zxbVar.m(this);
            zxbVar.a(p0c.g0);
        }
    }
}
