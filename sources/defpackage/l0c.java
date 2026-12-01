package defpackage;
public enum l0c extends x1c {
    public l0c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        p0c p0cVar = x1c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        szb szbVar = x1c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                hzbVar.m(this);
                                                hzbVar.k();
                                                hzbVar.c = szbVar;
                                                return;
                                            default:
                                                wk1Var.q();
                                                hzbVar.c = p0cVar;
                                                return;
                                        }
                                    } else {
                                        hzbVar.c = x1c.c0;
                                        return;
                                    }
                                } else {
                                    wk1Var.q();
                                    hzbVar.c = p0cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            hzbVar.l(this);
                            hzbVar.k();
                            hzbVar.c = szbVar;
                            return;
                        }
                    }
                    hzbVar.m(this);
                    hzbVar.i.v(d);
                    hzbVar.c = p0cVar;
                    return;
                }
                hzbVar.c = x1c.b0;
                return;
            }
            return;
        }
        hzbVar.m(this);
        hzbVar.i.v((char) 65533);
        hzbVar.c = p0cVar;
    }
}
