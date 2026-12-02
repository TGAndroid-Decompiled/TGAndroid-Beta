package defpackage;
public enum i1c extends q2c {
    public i1c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String h = jl1Var.h(q2c.I0);
        if (h.length() > 0) {
            a0cVar.i.w(h);
        }
        char d = jl1Var.d();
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
                                vzb vzbVar = a0cVar.i;
                                if (c != null) {
                                    vzbVar.x(c);
                                    return;
                                } else {
                                    vzbVar.v('&');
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
