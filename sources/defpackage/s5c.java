package defpackage;
public enum s5c extends e7c {
    public s5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        w5c w5cVar = e7c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        z4c z4cVar = e7c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                o4cVar.m(this);
                                                o4cVar.k();
                                                o4cVar.c = z4cVar;
                                                return;
                                            default:
                                                ul1Var.q();
                                                o4cVar.c = w5cVar;
                                                return;
                                        }
                                    } else {
                                        o4cVar.c = e7c.c0;
                                        return;
                                    }
                                } else {
                                    ul1Var.q();
                                    o4cVar.c = w5cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            o4cVar.l(this);
                            o4cVar.k();
                            o4cVar.c = z4cVar;
                            return;
                        }
                    }
                    o4cVar.m(this);
                    o4cVar.i.v(d);
                    o4cVar.c = w5cVar;
                    return;
                }
                o4cVar.c = e7c.b0;
                return;
            }
            return;
        }
        o4cVar.m(this);
        o4cVar.i.v((char) 65533);
        o4cVar.c = w5cVar;
    }
}
