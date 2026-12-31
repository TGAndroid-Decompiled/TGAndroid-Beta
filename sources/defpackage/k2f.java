package defpackage;
public enum k2f extends s3f {
    public k2f() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String h = fl1Var.h(s3f.L0);
        if (h.length() > 0) {
            c1fVar.i.w(h);
        }
        char d = fl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    n1f n1fVar = s3f.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            c1fVar.k();
                                            c1fVar.c = n1fVar;
                                            return;
                                        default:
                                            c1fVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = c1fVar.c('>', true);
                                x0f x0fVar = c1fVar.i;
                                if (c != null) {
                                    x0fVar.x(c);
                                    return;
                                } else {
                                    x0fVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        c1fVar.l(this);
                        c1fVar.c = n1fVar;
                        return;
                    }
                }
                c1fVar.m(this);
                c1fVar.i.v(d);
                return;
            }
            c1fVar.c = s3f.a0;
            return;
        }
        c1fVar.m(this);
        c1fVar.i.v((char) 65533);
    }
}
