package defpackage;
public enum q5c extends c7c {
    public q5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        u5c u5cVar = c7c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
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
                                                m4cVar.m(this);
                                                m4cVar.k();
                                                m4cVar.c = x4cVar;
                                                return;
                                            default:
                                                ul1Var.q();
                                                m4cVar.c = u5cVar;
                                                return;
                                        }
                                    } else {
                                        m4cVar.c = c7c.c0;
                                        return;
                                    }
                                } else {
                                    ul1Var.q();
                                    m4cVar.c = u5cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            m4cVar.l(this);
                            m4cVar.k();
                            m4cVar.c = x4cVar;
                            return;
                        }
                    }
                    m4cVar.m(this);
                    m4cVar.i.v(d);
                    m4cVar.c = u5cVar;
                    return;
                }
                m4cVar.c = c7c.b0;
                return;
            }
            return;
        }
        m4cVar.m(this);
        m4cVar.i.v((char) 65533);
        m4cVar.c = u5cVar;
    }
}
