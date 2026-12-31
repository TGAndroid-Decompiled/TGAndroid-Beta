package defpackage;
public enum t1f extends s3f {
    public t1f() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.o()) {
            c1fVar.e();
            c1fVar.h.append(fl1Var.i());
            c1fVar.h("<" + fl1Var.i());
            c1fVar.a(s3f.U);
        } else if (fl1Var.m('/')) {
            c1fVar.e();
            c1fVar.a(s3f.S);
        } else {
            c1fVar.f('<');
            c1fVar.c = s3f.O;
        }
    }
}
