package defpackage;
public enum u3c extends g5c {
    public u3c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        y3c y3cVar = g5c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        b3c b3cVar = g5c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                q2cVar.m(this);
                                                q2cVar.k();
                                                q2cVar.c = b3cVar;
                                                return;
                                            default:
                                                ul1Var.q();
                                                q2cVar.c = y3cVar;
                                                return;
                                        }
                                    } else {
                                        q2cVar.c = g5c.c0;
                                        return;
                                    }
                                } else {
                                    ul1Var.q();
                                    q2cVar.c = y3cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            q2cVar.l(this);
                            q2cVar.k();
                            q2cVar.c = b3cVar;
                            return;
                        }
                    }
                    q2cVar.m(this);
                    q2cVar.i.v(d);
                    q2cVar.c = y3cVar;
                    return;
                }
                q2cVar.c = g5c.b0;
                return;
            }
            return;
        }
        q2cVar.m(this);
        q2cVar.i.v((char) 65533);
        q2cVar.c = y3cVar;
    }
}
