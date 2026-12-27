package defpackage;
public enum mzd extends u0e {
    public mzd() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        String h = in1Var.h(u0e.L0);
        if (h.length() > 0) {
            eydVar.i.w(h);
        }
        char d = in1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    pyd pydVar = u0e.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            eydVar.k();
                                            eydVar.c = pydVar;
                                            return;
                                        default:
                                            eydVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = eydVar.c('>', true);
                                zxd zxdVar = eydVar.i;
                                if (c != null) {
                                    zxdVar.x(c);
                                    return;
                                } else {
                                    zxdVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        eydVar.l(this);
                        eydVar.c = pydVar;
                        return;
                    }
                }
                eydVar.m(this);
                eydVar.i.v(d);
                return;
            }
            eydVar.c = u0e.a0;
            return;
        }
        eydVar.m(this);
        eydVar.i.v((char) 65533);
    }
}
