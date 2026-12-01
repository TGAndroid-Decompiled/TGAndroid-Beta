package defpackage;
public enum g0c extends s1c {
    public g0c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        k0c k0cVar = s1c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        nzb nzbVar = s1c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                czbVar.m(this);
                                                czbVar.k();
                                                czbVar.c = nzbVar;
                                                return;
                                            default:
                                                wk1Var.q();
                                                czbVar.c = k0cVar;
                                                return;
                                        }
                                    } else {
                                        czbVar.c = s1c.c0;
                                        return;
                                    }
                                } else {
                                    wk1Var.q();
                                    czbVar.c = k0cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            czbVar.l(this);
                            czbVar.k();
                            czbVar.c = nzbVar;
                            return;
                        }
                    }
                    czbVar.m(this);
                    czbVar.i.v(d);
                    czbVar.c = k0cVar;
                    return;
                }
                czbVar.c = s1c.b0;
                return;
            }
            return;
        }
        czbVar.m(this);
        czbVar.i.v((char) 65533);
        czbVar.c = k0cVar;
    }
}
