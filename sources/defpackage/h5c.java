package defpackage;
public enum h5c extends t6c {
    public h5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        l5c l5cVar = t6c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        o4c o4cVar = t6c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                d4cVar.m(this);
                                                d4cVar.k();
                                                d4cVar.c = o4cVar;
                                                return;
                                            default:
                                                ul1Var.q();
                                                d4cVar.c = l5cVar;
                                                return;
                                        }
                                    } else {
                                        d4cVar.c = t6c.c0;
                                        return;
                                    }
                                } else {
                                    ul1Var.q();
                                    d4cVar.c = l5cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            d4cVar.l(this);
                            d4cVar.k();
                            d4cVar.c = o4cVar;
                            return;
                        }
                    }
                    d4cVar.m(this);
                    d4cVar.i.v(d);
                    d4cVar.c = l5cVar;
                    return;
                }
                d4cVar.c = t6c.b0;
                return;
            }
            return;
        }
        d4cVar.m(this);
        d4cVar.i.v((char) 65533);
        d4cVar.c = l5cVar;
    }
}
