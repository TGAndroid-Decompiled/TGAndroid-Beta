package defpackage;
public enum e3c extends m4c {
    public e3c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String h = pl1Var.h(m4c.I0);
        if (h.length() > 0) {
            w1cVar.i.w(h);
        }
        char d = pl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    h2c h2cVar = m4c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            w1cVar.k();
                                            w1cVar.c = h2cVar;
                                            return;
                                        default:
                                            w1cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = w1cVar.c('>', true);
                                r1c r1cVar = w1cVar.i;
                                if (c != null) {
                                    r1cVar.x(c);
                                    return;
                                } else {
                                    r1cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        w1cVar.l(this);
                        w1cVar.c = h2cVar;
                        return;
                    }
                }
                w1cVar.m(this);
                w1cVar.i.v(d);
                return;
            }
            w1cVar.c = m4c.X;
            return;
        }
        w1cVar.m(this);
        w1cVar.i.v((char) 65533);
    }
}
