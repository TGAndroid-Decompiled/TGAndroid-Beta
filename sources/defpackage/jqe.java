package defpackage;
public enum jqe extends vre {
    public jqe() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        nqe nqeVar = vre.g0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        qpe qpeVar = vre.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                fpeVar.m(this);
                                                fpeVar.k();
                                                fpeVar.c = qpeVar;
                                                return;
                                            default:
                                                xl1Var.q();
                                                fpeVar.c = nqeVar;
                                                return;
                                        }
                                    } else {
                                        fpeVar.c = vre.f0;
                                        return;
                                    }
                                } else {
                                    xl1Var.q();
                                    fpeVar.c = nqeVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            fpeVar.l(this);
                            fpeVar.k();
                            fpeVar.c = qpeVar;
                            return;
                        }
                    }
                    fpeVar.m(this);
                    fpeVar.i.v(d);
                    fpeVar.c = nqeVar;
                    return;
                }
                fpeVar.c = vre.e0;
                return;
            }
            return;
        }
        fpeVar.m(this);
        fpeVar.i.v((char) 65533);
        fpeVar.c = nqeVar;
    }
}
