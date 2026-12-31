package defpackage;
public enum a2f extends s3f {
    public a2f() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        x1f x1fVar = s3f.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            c1fVar.f(d);
                            c1fVar.c = x1fVar;
                            return;
                        }
                        c1fVar.l(this);
                        c1fVar.c = s3f.a;
                        return;
                    }
                    c1fVar.f(d);
                    c1fVar.c = s3f.f;
                    return;
                }
                c1fVar.f(d);
                c1fVar.c = s3f.Y;
                return;
            }
            c1fVar.f(d);
            return;
        }
        c1fVar.m(this);
        c1fVar.f((char) 65533);
        c1fVar.c = x1fVar;
    }
}
