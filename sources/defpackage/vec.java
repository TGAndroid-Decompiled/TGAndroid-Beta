package defpackage;
public enum vec extends hgc {
    public vec() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        zec zecVar = hgc.g0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        cec cecVar = hgc.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                rdcVar.m(this);
                                                rdcVar.k();
                                                rdcVar.c = cecVar;
                                                return;
                                            default:
                                                mn1Var.q();
                                                rdcVar.c = zecVar;
                                                return;
                                        }
                                    } else {
                                        rdcVar.c = hgc.f0;
                                        return;
                                    }
                                } else {
                                    mn1Var.q();
                                    rdcVar.c = zecVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            rdcVar.l(this);
                            rdcVar.k();
                            rdcVar.c = cecVar;
                            return;
                        }
                    }
                    rdcVar.m(this);
                    rdcVar.i.v(d);
                    rdcVar.c = zecVar;
                    return;
                }
                rdcVar.c = hgc.e0;
                return;
            }
            return;
        }
        rdcVar.m(this);
        rdcVar.i.v((char) 65533);
        rdcVar.c = zecVar;
    }
}
