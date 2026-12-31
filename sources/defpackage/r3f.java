package defpackage;
public enum r3f extends s3f {
    public r3f() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        boolean j = fl1Var.j();
        n1f n1fVar = s3f.a;
        if (j) {
            c1fVar.l(this);
            c1fVar.h("</");
            c1fVar.c = n1fVar;
        } else if (fl1Var.o()) {
            c1fVar.d(false);
            c1fVar.c = s3f.r;
        } else if (fl1Var.m('>')) {
            c1fVar.m(this);
            c1fVar.a(n1fVar);
        } else {
            c1fVar.m(this);
            c1fVar.a(s3f.j0);
        }
    }
}
