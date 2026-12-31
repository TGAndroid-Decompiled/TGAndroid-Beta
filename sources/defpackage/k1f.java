package defpackage;
public enum k1f extends s3f {
    public k1f() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        if (d != '!') {
            if (d != '/') {
                c1fVar.h("<");
                fl1Var.q();
                c1fVar.c = s3f.f;
                return;
            }
            c1fVar.e();
            c1fVar.c = s3f.K;
            return;
        }
        c1fVar.h("<!");
        c1fVar.c = s3f.M;
    }
}
