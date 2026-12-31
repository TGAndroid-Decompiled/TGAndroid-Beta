package defpackage;
public enum r1f extends s3f {
    public r1f() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.j()) {
            c1fVar.l(this);
            c1fVar.c = s3f.a;
            return;
        }
        char d = fl1Var.d();
        q1f q1fVar = s3f.O;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    c1fVar.f(d);
                    c1fVar.c = q1fVar;
                    return;
                }
                c1fVar.c = s3f.R;
                return;
            }
            c1fVar.f(d);
            c1fVar.c = s3f.Q;
            return;
        }
        c1fVar.m(this);
        c1fVar.f((char) 65533);
        c1fVar.c = q1fVar;
    }
}
