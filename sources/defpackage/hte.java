package defpackage;
public enum hte extends wue {
    public hte() {
        super("BeforeAttributeName", 33);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        ite iteVar = wue.b0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        rse rseVar = wue.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        gseVar.k();
                                        gseVar.c = rseVar;
                                        return;
                                    default:
                                        gseVar.i.A();
                                        yl1Var.q();
                                        gseVar.c = iteVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            gseVar.l(this);
                            gseVar.c = rseVar;
                            return;
                        }
                    } else {
                        gseVar.c = wue.i0;
                        return;
                    }
                }
                gseVar.m(this);
                gseVar.i.A();
                gseVar.i.u(d);
                gseVar.c = iteVar;
                return;
            }
            return;
        }
        gseVar.m(this);
        gseVar.i.A();
        yl1Var.q();
        gseVar.c = iteVar;
    }
}
