package defpackage;
public enum h8c extends t9c {
    public h8c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        l8c l8cVar = t9c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        o7c o7cVar = t9c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                d7cVar.m(this);
                                                d7cVar.k();
                                                d7cVar.c = o7cVar;
                                                return;
                                            default:
                                                rl1Var.q();
                                                d7cVar.c = l8cVar;
                                                return;
                                        }
                                    } else {
                                        d7cVar.c = t9c.c0;
                                        return;
                                    }
                                } else {
                                    rl1Var.q();
                                    d7cVar.c = l8cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            d7cVar.l(this);
                            d7cVar.k();
                            d7cVar.c = o7cVar;
                            return;
                        }
                    }
                    d7cVar.m(this);
                    d7cVar.i.v(d);
                    d7cVar.c = l8cVar;
                    return;
                }
                d7cVar.c = t9c.b0;
                return;
            }
            return;
        }
        d7cVar.m(this);
        d7cVar.i.v((char) 65533);
        d7cVar.c = l8cVar;
    }
}
