package defpackage;
public enum gyb extends szb {
    public gyb() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        kyb kybVar = szb.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        nxb nxbVar = szb.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                cxbVar.m(this);
                                                cxbVar.k();
                                                cxbVar.c = nxbVar;
                                                return;
                                            default:
                                                il1Var.q();
                                                cxbVar.c = kybVar;
                                                return;
                                        }
                                    } else {
                                        cxbVar.c = szb.c0;
                                        return;
                                    }
                                } else {
                                    il1Var.q();
                                    cxbVar.c = kybVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            cxbVar.l(this);
                            cxbVar.k();
                            cxbVar.c = nxbVar;
                            return;
                        }
                    }
                    cxbVar.m(this);
                    cxbVar.i.v(d);
                    cxbVar.c = kybVar;
                    return;
                }
                cxbVar.c = szb.b0;
                return;
            }
            return;
        }
        cxbVar.m(this);
        cxbVar.i.v((char) 65533);
        cxbVar.c = kybVar;
    }
}
