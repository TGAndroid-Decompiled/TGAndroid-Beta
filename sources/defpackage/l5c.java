package defpackage;
public enum l5c extends t6c {
    public l5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        String h = ul1Var.h(t6c.I0);
        if (h.length() > 0) {
            d4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    o4c o4cVar = t6c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            d4cVar.k();
                                            d4cVar.c = o4cVar;
                                            return;
                                        default:
                                            d4cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = d4cVar.c('>', true);
                                x3c x3cVar = d4cVar.i;
                                if (c != null) {
                                    x3cVar.x(c);
                                    return;
                                } else {
                                    x3cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        d4cVar.l(this);
                        d4cVar.c = o4cVar;
                        return;
                    }
                }
                d4cVar.m(this);
                d4cVar.i.v(d);
                return;
            }
            d4cVar.c = t6c.X;
            return;
        }
        d4cVar.m(this);
        d4cVar.i.v((char) 65533);
    }
}
