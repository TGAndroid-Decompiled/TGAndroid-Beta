package defpackage;
public enum u5c extends c7c {
    public u5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String h = ul1Var.h(c7c.I0);
        if (h.length() > 0) {
            m4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    x4c x4cVar = c7c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            m4cVar.k();
                                            m4cVar.c = x4cVar;
                                            return;
                                        default:
                                            m4cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = m4cVar.c('>', true);
                                g4c g4cVar = m4cVar.i;
                                if (c != null) {
                                    g4cVar.x(c);
                                    return;
                                } else {
                                    g4cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        m4cVar.l(this);
                        m4cVar.c = x4cVar;
                        return;
                    }
                }
                m4cVar.m(this);
                m4cVar.i.v(d);
                return;
            }
            m4cVar.c = c7c.X;
            return;
        }
        m4cVar.m(this);
        m4cVar.i.v((char) 65533);
    }
}
