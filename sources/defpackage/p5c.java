package defpackage;
public enum p5c extends c7c {
    public p5c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        o5c o5cVar = c7c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        x4c x4cVar = c7c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        m4cVar.c = c7c.a0;
                                        return;
                                    case '>':
                                        m4cVar.k();
                                        m4cVar.c = x4cVar;
                                        return;
                                    default:
                                        m4cVar.i.A();
                                        ul1Var.q();
                                        m4cVar.c = o5cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            m4cVar.l(this);
                            m4cVar.c = x4cVar;
                            return;
                        }
                    } else {
                        m4cVar.c = c7c.f0;
                        return;
                    }
                }
                m4cVar.m(this);
                m4cVar.i.A();
                m4cVar.i.u(d);
                m4cVar.c = o5cVar;
                return;
            }
            return;
        }
        m4cVar.m(this);
        m4cVar.i.u((char) 65533);
        m4cVar.c = o5cVar;
    }
}
