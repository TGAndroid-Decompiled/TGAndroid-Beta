package defpackage;
public enum t2c extends f4c {
    public t2c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        x2c x2cVar = f4c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        a2c a2cVar = f4c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                p1cVar.m(this);
                                                p1cVar.k();
                                                p1cVar.c = a2cVar;
                                                return;
                                            default:
                                                jl1Var.q();
                                                p1cVar.c = x2cVar;
                                                return;
                                        }
                                    } else {
                                        p1cVar.c = f4c.c0;
                                        return;
                                    }
                                } else {
                                    jl1Var.q();
                                    p1cVar.c = x2cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            p1cVar.l(this);
                            p1cVar.k();
                            p1cVar.c = a2cVar;
                            return;
                        }
                    }
                    p1cVar.m(this);
                    p1cVar.i.v(d);
                    p1cVar.c = x2cVar;
                    return;
                }
                p1cVar.c = f4c.b0;
                return;
            }
            return;
        }
        p1cVar.m(this);
        p1cVar.i.v((char) 65533);
        p1cVar.c = x2cVar;
    }
}
