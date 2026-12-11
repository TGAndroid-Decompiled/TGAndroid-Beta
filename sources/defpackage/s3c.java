package defpackage;
public enum s3c extends a5c {
    public s3c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String h = rl1Var.h(a5c.I0);
        if (h.length() > 0) {
            k2cVar.i.w(h);
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    v2c v2cVar = a5c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            k2cVar.k();
                                            k2cVar.c = v2cVar;
                                            return;
                                        default:
                                            k2cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = k2cVar.c('>', true);
                                f2c f2cVar = k2cVar.i;
                                if (c != null) {
                                    f2cVar.x(c);
                                    return;
                                } else {
                                    f2cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        k2cVar.l(this);
                        k2cVar.c = v2cVar;
                        return;
                    }
                }
                k2cVar.m(this);
                k2cVar.i.v(d);
                return;
            }
            k2cVar.c = a5c.X;
            return;
        }
        k2cVar.m(this);
        k2cVar.i.v((char) 65533);
    }
}
