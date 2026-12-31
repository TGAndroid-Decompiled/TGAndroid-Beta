package defpackage;
public enum g1f extends s3f {
    public g1f() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(c1f c1fVar, fl1 fl1Var) {
        c1fVar.h("</".concat(c1fVar.h.toString()));
        fl1Var.q();
        c1fVar.c = s3f.c;
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.o()) {
            String e = fl1Var.e();
            c1fVar.i.y(e);
            c1fVar.h.append(e);
            return;
        }
        char d = fl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(c1fVar, fl1Var);
                } else if (c1fVar.n()) {
                    c1fVar.k();
                    c1fVar.c = s3f.a;
                } else {
                    e(c1fVar, fl1Var);
                }
            } else if (c1fVar.n()) {
                c1fVar.c = s3f.i0;
            } else {
                e(c1fVar, fl1Var);
            }
        } else if (c1fVar.n()) {
            c1fVar.c = s3f.a0;
        } else {
            e(c1fVar, fl1Var);
        }
    }
}
