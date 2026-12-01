package defpackage;
public enum j0c extends v1c {
    public j0c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        n0c n0cVar = v1c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        qzb qzbVar = v1c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                fzbVar.m(this);
                                                fzbVar.k();
                                                fzbVar.c = qzbVar;
                                                return;
                                            default:
                                                wk1Var.q();
                                                fzbVar.c = n0cVar;
                                                return;
                                        }
                                    } else {
                                        fzbVar.c = v1c.c0;
                                        return;
                                    }
                                } else {
                                    wk1Var.q();
                                    fzbVar.c = n0cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            fzbVar.l(this);
                            fzbVar.k();
                            fzbVar.c = qzbVar;
                            return;
                        }
                    }
                    fzbVar.m(this);
                    fzbVar.i.v(d);
                    fzbVar.c = n0cVar;
                    return;
                }
                fzbVar.c = v1c.b0;
                return;
            }
            return;
        }
        fzbVar.m(this);
        fzbVar.i.v((char) 65533);
        fzbVar.c = n0cVar;
    }
}
