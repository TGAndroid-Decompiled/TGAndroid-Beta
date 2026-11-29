package defpackage;
public enum kyb extends szb {
    public kyb() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        String h = il1Var.h(szb.I0);
        if (h.length() > 0) {
            cxbVar.i.w(h);
        }
        char d = il1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    nxb nxbVar = szb.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            cxbVar.k();
                                            cxbVar.c = nxbVar;
                                            return;
                                        default:
                                            cxbVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = cxbVar.c('>', true);
                                xwb xwbVar = cxbVar.i;
                                if (c != null) {
                                    xwbVar.x(c);
                                    return;
                                } else {
                                    xwbVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        cxbVar.l(this);
                        cxbVar.c = nxbVar;
                        return;
                    }
                }
                cxbVar.m(this);
                cxbVar.i.v(d);
                return;
            }
            cxbVar.c = szb.X;
            return;
        }
        cxbVar.m(this);
        cxbVar.i.v((char) 65533);
    }
}
