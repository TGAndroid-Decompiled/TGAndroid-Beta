package defpackage;
public enum o2f extends s3f {
    public o2f() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.k("--")) {
            c1fVar.n.s();
            c1fVar.c = s3f.l0;
        } else if (fl1Var.l("DOCTYPE")) {
            c1fVar.c = s3f.r0;
        } else if (fl1Var.k("[CDATA[")) {
            c1fVar.e();
            c1fVar.c = s3f.H0;
        } else {
            c1fVar.m(this);
            c1fVar.a(s3f.j0);
        }
    }
}
