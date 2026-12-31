package defpackage;
public enum a3f extends s3f {
    public a3f() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    n1f n1fVar = s3f.a;
                    if (d != '>') {
                        if (d != 65535) {
                            c1fVar.m(this);
                            c1fVar.c = s3f.G0;
                            return;
                        }
                        c1fVar.l(this);
                        c1fVar.j();
                        c1fVar.c = n1fVar;
                        return;
                    }
                    c1fVar.m(this);
                    c1fVar.j();
                    c1fVar.c = n1fVar;
                    return;
                }
                c1fVar.m(this);
                c1fVar.c = s3f.y0;
                return;
            }
            c1fVar.m(this);
            c1fVar.c = s3f.x0;
            return;
        }
        c1fVar.c = s3f.w0;
    }
}
