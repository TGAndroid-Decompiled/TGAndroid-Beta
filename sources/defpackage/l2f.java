package defpackage;
public enum l2f extends s3f {
    public l2f() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        d2f d2fVar = s3f.a0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                n1f n1fVar = s3f.a;
                if (d != '>') {
                    if (d != 65535) {
                        c1fVar.m(this);
                        fl1Var.q();
                        c1fVar.c = d2fVar;
                        return;
                    }
                    c1fVar.l(this);
                    c1fVar.c = n1fVar;
                    return;
                }
                c1fVar.k();
                c1fVar.c = n1fVar;
                return;
            }
            c1fVar.c = s3f.i0;
            return;
        }
        c1fVar.c = d2fVar;
    }
}
