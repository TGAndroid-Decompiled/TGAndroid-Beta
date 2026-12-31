package defpackage;
public enum p1f extends s3f {
    public p1f() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.m('-')) {
            c1fVar.f('-');
            c1fVar.a(s3f.Q);
            return;
        }
        c1fVar.c = s3f.f;
    }
}
