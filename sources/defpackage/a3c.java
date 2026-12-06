package defpackage;
public enum a3c extends m4c {
    public a3c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        e3c e3cVar = m4c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        h2c h2cVar = m4c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                w1cVar.m(this);
                                                w1cVar.k();
                                                w1cVar.c = h2cVar;
                                                return;
                                            default:
                                                pl1Var.q();
                                                w1cVar.c = e3cVar;
                                                return;
                                        }
                                    } else {
                                        w1cVar.c = m4c.c0;
                                        return;
                                    }
                                } else {
                                    pl1Var.q();
                                    w1cVar.c = e3cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            w1cVar.l(this);
                            w1cVar.k();
                            w1cVar.c = h2cVar;
                            return;
                        }
                    }
                    w1cVar.m(this);
                    w1cVar.i.v(d);
                    w1cVar.c = e3cVar;
                    return;
                }
                w1cVar.c = m4c.b0;
                return;
            }
            return;
        }
        w1cVar.m(this);
        w1cVar.i.v((char) 65533);
        w1cVar.c = e3cVar;
    }
}
