package defpackage;
public enum izd extends u0e {
    public izd() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        mzd mzdVar = u0e.g0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        pyd pydVar = u0e.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                eydVar.m(this);
                                                eydVar.k();
                                                eydVar.c = pydVar;
                                                return;
                                            default:
                                                in1Var.q();
                                                eydVar.c = mzdVar;
                                                return;
                                        }
                                    } else {
                                        eydVar.c = u0e.f0;
                                        return;
                                    }
                                } else {
                                    in1Var.q();
                                    eydVar.c = mzdVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            eydVar.l(this);
                            eydVar.k();
                            eydVar.c = pydVar;
                            return;
                        }
                    }
                    eydVar.m(this);
                    eydVar.i.v(d);
                    eydVar.c = mzdVar;
                    return;
                }
                eydVar.c = u0e.e0;
                return;
            }
            return;
        }
        eydVar.m(this);
        eydVar.i.v((char) 65533);
        eydVar.c = mzdVar;
    }
}
