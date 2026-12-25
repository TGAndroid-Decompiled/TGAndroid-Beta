package defpackage;
public enum tec extends hgc {
    public tec() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String h = mn1Var.h(hgc.K0);
        mdc mdcVar = rdcVar.i;
        String str = mdcVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        mdcVar.g = h;
        char d = mn1Var.d();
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
                                        rdcVar.i.u(d);
                                        return;
                                }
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
                rdcVar.i.u(d);
                return;
            }
            rdcVar.c = hgc.c0;
            return;
        }
        rdcVar.m(this);
        rdcVar.i.u((char) 65533);
    }
}
