package defpackage;
public enum s5c extends a7c {
    public s5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String h = ul1Var.h(a7c.I0);
        if (h.length() > 0) {
            k4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    v4c v4cVar = a7c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            k4cVar.k();
                                            k4cVar.c = v4cVar;
                                            return;
                                        default:
                                            k4cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = k4cVar.c('>', true);
                                e4c e4cVar = k4cVar.i;
                                if (c != null) {
                                    e4cVar.x(c);
                                    return;
                                } else {
                                    e4cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        k4cVar.l(this);
                        k4cVar.c = v4cVar;
                        return;
                    }
                }
                k4cVar.m(this);
                k4cVar.i.v(d);
                return;
            }
            k4cVar.c = a7c.X;
            return;
        }
        k4cVar.m(this);
        k4cVar.i.v((char) 65533);
    }
}
