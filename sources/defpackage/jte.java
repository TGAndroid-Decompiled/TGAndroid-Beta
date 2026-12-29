package defpackage;
public enum jte extends wue {
    public jte() {
        super("AfterAttributeName", 35);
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
                                        break;
                                    case '=':
                                        gseVar.c = wue.d0;
                                        return;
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
        gseVar.i.u((char) 65533);
        gseVar.c = iteVar;
    }
}
