package defpackage;
public enum kse extends wue {
    public kse() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(gse gseVar, yl1 yl1Var) {
        gseVar.h("</".concat(gseVar.h.toString()));
        yl1Var.q();
        gseVar.c = wue.c;
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            String e = yl1Var.e();
            gseVar.i.y(e);
            gseVar.h.append(e);
            return;
        }
        char d = yl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(gseVar, yl1Var);
                } else if (gseVar.n()) {
                    gseVar.k();
                    gseVar.c = wue.a;
                } else {
                    e(gseVar, yl1Var);
                }
            } else if (gseVar.n()) {
                gseVar.c = wue.i0;
            } else {
                e(gseVar, yl1Var);
            }
        } else if (gseVar.n()) {
            gseVar.c = wue.a0;
        } else {
            e(gseVar, yl1Var);
        }
    }
}
