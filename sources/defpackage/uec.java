package defpackage;
public enum uec extends hgc {
    public uec() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        tec tecVar = hgc.b0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        cec cecVar = hgc.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        rdcVar.c = hgc.d0;
                                        return;
                                    case '>':
                                        rdcVar.k();
                                        rdcVar.c = cecVar;
                                        return;
                                    default:
                                        rdcVar.i.A();
                                        mn1Var.q();
                                        rdcVar.c = tecVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            rdcVar.l(this);
                            rdcVar.c = cecVar;
                            return;
                        }
                    } else {
                        rdcVar.c = hgc.i0;
                        return;
                    }
                }
                rdcVar.m(this);
                rdcVar.i.A();
                rdcVar.i.u(d);
                rdcVar.c = tecVar;
                return;
            }
            return;
        }
        rdcVar.m(this);
        rdcVar.i.u((char) 65533);
        rdcVar.c = tecVar;
    }
}
