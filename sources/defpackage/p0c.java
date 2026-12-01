package defpackage;
public enum p0c extends x1c {
    public p0c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String h = wk1Var.h(x1c.I0);
        if (h.length() > 0) {
            hzbVar.i.w(h);
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    szb szbVar = x1c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            hzbVar.k();
                                            hzbVar.c = szbVar;
                                            return;
                                        default:
                                            hzbVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = hzbVar.c('>', true);
                                czb czbVar = hzbVar.i;
                                if (c != null) {
                                    czbVar.x(c);
                                    return;
                                } else {
                                    czbVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        hzbVar.l(this);
                        hzbVar.c = szbVar;
                        return;
                    }
                }
                hzbVar.m(this);
                hzbVar.i.v(d);
                return;
            }
            hzbVar.c = x1c.X;
            return;
        }
        hzbVar.m(this);
        hzbVar.i.v((char) 65533);
    }
}
