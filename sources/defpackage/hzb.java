package defpackage;
public enum hzb extends p0c {
    public hzb() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String h = kk1Var.h(p0c.I0);
        if (h.length() > 0) {
            zxbVar.i.w(h);
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    kyb kybVar = p0c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            zxbVar.k();
                                            zxbVar.c = kybVar;
                                            return;
                                        default:
                                            zxbVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = zxbVar.c('>', true);
                                uxb uxbVar = zxbVar.i;
                                if (c != null) {
                                    uxbVar.x(c);
                                    return;
                                } else {
                                    uxbVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        zxbVar.l(this);
                        zxbVar.c = kybVar;
                        return;
                    }
                }
                zxbVar.m(this);
                zxbVar.i.v(d);
                return;
            }
            zxbVar.c = p0c.X;
            return;
        }
        zxbVar.m(this);
        zxbVar.i.v((char) 65533);
    }
}
