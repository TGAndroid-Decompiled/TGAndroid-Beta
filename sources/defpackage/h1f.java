package defpackage;
public enum h1f extends s3f {
    public h1f() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.m('/')) {
            c1fVar.e();
            c1fVar.a(s3f.H);
            return;
        }
        c1fVar.f('<');
        c1fVar.c = s3f.e;
    }
}
