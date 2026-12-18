package defpackage;
public enum dec extends lfc {
    public dec() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        String h = qm1Var.h(lfc.L0);
        if (h.length() > 0) {
            vccVar.i.w(h);
        }
        char d = qm1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    gdc gdcVar = lfc.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            vccVar.k();
                                            vccVar.c = gdcVar;
                                            return;
                                        default:
                                            vccVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = vccVar.c('>', true);
                                qcc qccVar = vccVar.i;
                                if (c != null) {
                                    qccVar.x(c);
                                    return;
                                } else {
                                    qccVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        vccVar.l(this);
                        vccVar.c = gdcVar;
                        return;
                    }
                }
                vccVar.m(this);
                vccVar.i.v(d);
                return;
            }
            vccVar.c = lfc.a0;
            return;
        }
        vccVar.m(this);
        vccVar.i.v((char) 65533);
    }
}
