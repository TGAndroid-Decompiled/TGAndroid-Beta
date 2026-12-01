package defpackage;
public enum k0c extends s1c {
    public k0c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        String h = wk1Var.h(s1c.I0);
        if (h.length() > 0) {
            czbVar.i.w(h);
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    nzb nzbVar = s1c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            czbVar.k();
                                            czbVar.c = nzbVar;
                                            return;
                                        default:
                                            czbVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = czbVar.c('>', true);
                                xyb xybVar = czbVar.i;
                                if (c != null) {
                                    xybVar.x(c);
                                    return;
                                } else {
                                    xybVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        czbVar.l(this);
                        czbVar.c = nzbVar;
                        return;
                    }
                }
                czbVar.m(this);
                czbVar.i.v(d);
                return;
            }
            czbVar.c = s1c.X;
            return;
        }
        czbVar.m(this);
        czbVar.i.v((char) 65533);
    }
}
