package defpackage;
public enum nqe extends vre {
    public nqe() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String h = xl1Var.h(vre.L0);
        if (h.length() > 0) {
            fpeVar.i.w(h);
        }
        char d = xl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    qpe qpeVar = vre.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            fpeVar.k();
                                            fpeVar.c = qpeVar;
                                            return;
                                        default:
                                            fpeVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = fpeVar.c('>', true);
                                ape apeVar = fpeVar.i;
                                if (c != null) {
                                    apeVar.x(c);
                                    return;
                                } else {
                                    apeVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        fpeVar.l(this);
                        fpeVar.c = qpeVar;
                        return;
                    }
                }
                fpeVar.m(this);
                fpeVar.i.v(d);
                return;
            }
            fpeVar.c = vre.a0;
            return;
        }
        fpeVar.m(this);
        fpeVar.i.v((char) 65533);
    }
}
