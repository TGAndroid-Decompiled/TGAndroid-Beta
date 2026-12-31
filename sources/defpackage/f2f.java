package defpackage;
public enum f2f extends s3f {
    public f2f() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        e2f e2fVar = s3f.b0;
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
                                        c1fVar.i.A();
                                        fl1Var.q();
                                        c1fVar.c = e2fVar;
                                        return;
                                }
                            } else {
                                return;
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
                c1fVar.i.A();
                c1fVar.i.u(d);
                c1fVar.c = e2fVar;
                return;
            }
            return;
        }
        c1fVar.m(this);
        c1fVar.i.u((char) 65533);
        c1fVar.c = e2fVar;
    }
}
