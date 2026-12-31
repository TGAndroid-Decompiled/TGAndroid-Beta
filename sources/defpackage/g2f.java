package defpackage;
public enum g2f extends s3f {
    public g2f() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        k2f k2fVar = s3f.g0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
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
                                                c1fVar.m(this);
                                                c1fVar.k();
                                                c1fVar.c = n1fVar;
                                                return;
                                            default:
                                                fl1Var.q();
                                                c1fVar.c = k2fVar;
                                                return;
                                        }
                                    } else {
                                        c1fVar.c = s3f.f0;
                                        return;
                                    }
                                } else {
                                    fl1Var.q();
                                    c1fVar.c = k2fVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            c1fVar.l(this);
                            c1fVar.k();
                            c1fVar.c = n1fVar;
                            return;
                        }
                    }
                    c1fVar.m(this);
                    c1fVar.i.v(d);
                    c1fVar.c = k2fVar;
                    return;
                }
                c1fVar.c = s3f.e0;
                return;
            }
            return;
        }
        c1fVar.m(this);
        c1fVar.i.v((char) 65533);
        c1fVar.c = k2fVar;
    }
}
