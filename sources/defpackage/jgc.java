package defpackage;
public enum jgc extends rhc {
    public jgc() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        String h = on1Var.h(rhc.L0);
        if (h.length() > 0) {
            bfcVar.i.w(h);
        }
        char d = on1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    mfc mfcVar = rhc.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            bfcVar.k();
                                            bfcVar.c = mfcVar;
                                            return;
                                        default:
                                            bfcVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = bfcVar.c('>', true);
                                wec wecVar = bfcVar.i;
                                if (c != null) {
                                    wecVar.x(c);
                                    return;
                                } else {
                                    wecVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        bfcVar.l(this);
                        bfcVar.c = mfcVar;
                        return;
                    }
                }
                bfcVar.m(this);
                bfcVar.i.v(d);
                return;
            }
            bfcVar.c = rhc.a0;
            return;
        }
        bfcVar.m(this);
        bfcVar.i.v((char) 65533);
    }
}
