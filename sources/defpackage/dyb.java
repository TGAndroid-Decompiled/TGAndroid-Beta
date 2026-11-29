package defpackage;
public enum dyb extends szb {
    public dyb() {
        super("BeforeAttributeName", 33);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        eyb eybVar = szb.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        nxb nxbVar = szb.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        cxbVar.k();
                                        cxbVar.c = nxbVar;
                                        return;
                                    default:
                                        cxbVar.i.A();
                                        il1Var.q();
                                        cxbVar.c = eybVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            cxbVar.l(this);
                            cxbVar.c = nxbVar;
                            return;
                        }
                    } else {
                        cxbVar.c = szb.f0;
                        return;
                    }
                }
                cxbVar.m(this);
                cxbVar.i.A();
                cxbVar.i.u(d);
                cxbVar.c = eybVar;
                return;
            }
            return;
        }
        cxbVar.m(this);
        cxbVar.i.A();
        il1Var.q();
        cxbVar.c = eybVar;
    }
}
