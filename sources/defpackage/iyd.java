package defpackage;
public enum iyd extends u0e {
    public iyd() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(eyd eydVar, in1 in1Var) {
        eydVar.h("</".concat(eydVar.h.toString()));
        in1Var.q();
        eydVar.c = u0e.c;
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            String e = in1Var.e();
            eydVar.i.y(e);
            eydVar.h.append(e);
            return;
        }
        char d = in1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(eydVar, in1Var);
                } else if (eydVar.n()) {
                    eydVar.k();
                    eydVar.c = u0e.a;
                } else {
                    e(eydVar, in1Var);
                }
            } else if (eydVar.n()) {
                eydVar.c = u0e.i0;
            } else {
                e(eydVar, in1Var);
            }
        } else if (eydVar.n()) {
            eydVar.c = u0e.a0;
        } else {
            e(eydVar, in1Var);
        }
    }
}
