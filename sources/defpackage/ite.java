package defpackage;
public enum ite extends wue {
    public ite() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        String h = yl1Var.h(wue.K0);
        bse bseVar = gseVar.i;
        String str = bseVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        bseVar.g = h;
        char d = yl1Var.d();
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
                                        gseVar.i.u(d);
                                        return;
                                }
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
                gseVar.i.u(d);
                return;
            }
            gseVar.c = wue.c0;
            return;
        }
        gseVar.m(this);
        gseVar.i.u((char) 65533);
    }
}
