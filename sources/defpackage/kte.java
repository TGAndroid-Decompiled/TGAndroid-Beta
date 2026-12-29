package defpackage;
public enum kte extends wue {
    public kte() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        ote oteVar = wue.g0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        rse rseVar = wue.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                gseVar.m(this);
                                                gseVar.k();
                                                gseVar.c = rseVar;
                                                return;
                                            default:
                                                yl1Var.q();
                                                gseVar.c = oteVar;
                                                return;
                                        }
                                    } else {
                                        gseVar.c = wue.f0;
                                        return;
                                    }
                                } else {
                                    yl1Var.q();
                                    gseVar.c = oteVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            gseVar.l(this);
                            gseVar.k();
                            gseVar.c = rseVar;
                            return;
                        }
                    }
                    gseVar.m(this);
                    gseVar.i.v(d);
                    gseVar.c = oteVar;
                    return;
                }
                gseVar.c = wue.e0;
                return;
            }
            return;
        }
        gseVar.m(this);
        gseVar.i.v((char) 65533);
        gseVar.c = oteVar;
    }
}
