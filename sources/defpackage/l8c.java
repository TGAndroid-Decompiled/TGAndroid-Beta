package defpackage;
public enum l8c extends t9c {
    public l8c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        String h = rl1Var.h(t9c.I0);
        if (h.length() > 0) {
            d7cVar.i.w(h);
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    o7c o7cVar = t9c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            d7cVar.k();
                                            d7cVar.c = o7cVar;
                                            return;
                                        default:
                                            d7cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = d7cVar.c('>', true);
                                y6c y6cVar = d7cVar.i;
                                if (c != null) {
                                    y6cVar.x(c);
                                    return;
                                } else {
                                    y6cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        d7cVar.l(this);
                        d7cVar.c = o7cVar;
                        return;
                    }
                }
                d7cVar.m(this);
                d7cVar.i.v(d);
                return;
            }
            d7cVar.c = t9c.X;
            return;
        }
        d7cVar.m(this);
        d7cVar.i.v((char) 65533);
    }
}
