package defpackage;
public enum ote extends wue {
    public ote() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        String h = yl1Var.h(wue.L0);
        if (h.length() > 0) {
            gseVar.i.w(h);
        }
        char d = yl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    rse rseVar = wue.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            gseVar.k();
                                            gseVar.c = rseVar;
                                            return;
                                        default:
                                            gseVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = gseVar.c('>', true);
                                bse bseVar = gseVar.i;
                                if (c != null) {
                                    bseVar.x(c);
                                    return;
                                } else {
                                    bseVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        gseVar.l(this);
                        gseVar.c = rseVar;
                        return;
                    }
                }
                gseVar.m(this);
                gseVar.i.v(d);
                return;
            }
            gseVar.c = wue.a0;
            return;
        }
        gseVar.m(this);
        gseVar.i.v((char) 65533);
    }
}
