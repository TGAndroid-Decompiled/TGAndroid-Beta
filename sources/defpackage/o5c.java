package defpackage;
public enum o5c extends c7c {
    public o5c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String h = ul1Var.h(c7c.H0);
        g4c g4cVar = m4cVar.i;
        String str = g4cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        g4cVar.g = h;
        char d = ul1Var.d();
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
                                        m4cVar.i.u(d);
                                        return;
                                }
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
                m4cVar.i.u(d);
                return;
            }
            m4cVar.c = c7c.Z;
            return;
        }
        m4cVar.m(this);
        m4cVar.i.u((char) 65533);
    }
}
