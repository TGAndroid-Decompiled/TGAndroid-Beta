package defpackage;
public enum ayb extends izb {
    public ayb() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        String h = kk1Var.h(izb.I0);
        if (h.length() > 0) {
            swbVar.i.w(h);
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    dxb dxbVar = izb.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            swbVar.k();
                                            swbVar.c = dxbVar;
                                            return;
                                        default:
                                            swbVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = swbVar.c('>', true);
                                nwb nwbVar = swbVar.i;
                                if (c != null) {
                                    nwbVar.x(c);
                                    return;
                                } else {
                                    nwbVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        swbVar.l(this);
                        swbVar.c = dxbVar;
                        return;
                    }
                }
                swbVar.m(this);
                swbVar.i.v(d);
                return;
            }
            swbVar.c = izb.X;
            return;
        }
        swbVar.m(this);
        swbVar.i.v((char) 65533);
    }
}
