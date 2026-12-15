package defpackage;
public enum o5c extends a7c {
    public o5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        s5c s5cVar = a7c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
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
                                                k4cVar.m(this);
                                                k4cVar.k();
                                                k4cVar.c = v4cVar;
                                                return;
                                            default:
                                                ul1Var.q();
                                                k4cVar.c = s5cVar;
                                                return;
                                        }
                                    } else {
                                        k4cVar.c = a7c.c0;
                                        return;
                                    }
                                } else {
                                    ul1Var.q();
                                    k4cVar.c = s5cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            k4cVar.l(this);
                            k4cVar.k();
                            k4cVar.c = v4cVar;
                            return;
                        }
                    }
                    k4cVar.m(this);
                    k4cVar.i.v(d);
                    k4cVar.c = s5cVar;
                    return;
                }
                k4cVar.c = a7c.b0;
                return;
            }
            return;
        }
        k4cVar.m(this);
        k4cVar.i.v((char) 65533);
        k4cVar.c = s5cVar;
    }
}
