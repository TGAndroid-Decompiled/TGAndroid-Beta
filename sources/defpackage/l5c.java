package defpackage;
public enum l5c extends a7c {
    public l5c() {
        super("BeforeAttributeName", 33);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        m5c m5cVar = a7c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        v4c v4cVar = a7c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        k4cVar.k();
                                        k4cVar.c = v4cVar;
                                        return;
                                    default:
                                        k4cVar.i.A();
                                        ul1Var.q();
                                        k4cVar.c = m5cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            k4cVar.l(this);
                            k4cVar.c = v4cVar;
                            return;
                        }
                    } else {
                        k4cVar.c = a7c.f0;
                        return;
                    }
                }
                k4cVar.m(this);
                k4cVar.i.A();
                k4cVar.i.u(d);
                k4cVar.c = m5cVar;
                return;
            }
            return;
        }
        k4cVar.m(this);
        k4cVar.i.A();
        ul1Var.q();
        k4cVar.c = m5cVar;
    }
}
