package defpackage;
public enum e1c extends q2c {
    public e1c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        i1c i1cVar = q2c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        l0c l0cVar = q2c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                a0cVar.m(this);
                                                a0cVar.k();
                                                a0cVar.c = l0cVar;
                                                return;
                                            default:
                                                kl1Var.q();
                                                a0cVar.c = i1cVar;
                                                return;
                                        }
                                    } else {
                                        a0cVar.c = q2c.c0;
                                        return;
                                    }
                                } else {
                                    kl1Var.q();
                                    a0cVar.c = i1cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            a0cVar.l(this);
                            a0cVar.k();
                            a0cVar.c = l0cVar;
                            return;
                        }
                    }
                    a0cVar.m(this);
                    a0cVar.i.v(d);
                    a0cVar.c = i1cVar;
                    return;
                }
                a0cVar.c = q2c.b0;
                return;
            }
            return;
        }
        a0cVar.m(this);
        a0cVar.i.v((char) 65533);
        a0cVar.c = i1cVar;
    }
}
