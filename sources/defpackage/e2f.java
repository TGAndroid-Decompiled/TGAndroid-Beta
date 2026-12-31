package defpackage;
public enum e2f extends s3f {
    public e2f() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String h = fl1Var.h(s3f.K0);
        x0f x0fVar = c1fVar.i;
        String str = x0fVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        x0fVar.g = h;
        char d = fl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        n1f n1fVar = s3f.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        c1fVar.c = s3f.d0;
                                        return;
                                    case '>':
                                        c1fVar.k();
                                        c1fVar.c = n1fVar;
                                        return;
                                    default:
                                        c1fVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            c1fVar.l(this);
                            c1fVar.c = n1fVar;
                            return;
                        }
                    } else {
                        c1fVar.c = s3f.i0;
                        return;
                    }
                }
                c1fVar.m(this);
                c1fVar.i.u(d);
                return;
            }
            c1fVar.c = s3f.c0;
            return;
        }
        c1fVar.m(this);
        c1fVar.i.u((char) 65533);
    }
}
