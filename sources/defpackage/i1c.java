package defpackage;
public enum i1c extends q2c {
    public i1c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String h = kl1Var.h(q2c.I0);
        if (h.length() > 0) {
            a0cVar.i.w(h);
        }
        char d = kl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    l0c l0cVar = q2c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            a0cVar.k();
                                            a0cVar.c = l0cVar;
                                            return;
                                        default:
                                            a0cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = a0cVar.c('>', true);
                                uzb uzbVar = a0cVar.i;
                                if (c != null) {
                                    uzbVar.x(c);
                                    return;
                                } else {
                                    uzbVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        a0cVar.l(this);
                        a0cVar.c = l0cVar;
                        return;
                    }
                }
                a0cVar.m(this);
                a0cVar.i.v(d);
                return;
            }
            a0cVar.c = q2c.X;
            return;
        }
        a0cVar.m(this);
        a0cVar.i.v((char) 65533);
    }
}
