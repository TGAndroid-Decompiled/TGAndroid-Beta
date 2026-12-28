package defpackage;
public enum jpe extends vre {
    public jpe() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(fpe fpeVar, xl1 xl1Var) {
        fpeVar.h("</".concat(fpeVar.h.toString()));
        xl1Var.q();
        fpeVar.c = vre.c;
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            String e = xl1Var.e();
            fpeVar.i.y(e);
            fpeVar.h.append(e);
            return;
        }
        char d = xl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(fpeVar, xl1Var);
                } else if (fpeVar.n()) {
                    fpeVar.k();
                    fpeVar.c = vre.a;
                } else {
                    e(fpeVar, xl1Var);
                }
            } else if (fpeVar.n()) {
                fpeVar.c = vre.i0;
            } else {
                e(fpeVar, xl1Var);
            }
        } else if (fpeVar.n()) {
            fpeVar.c = vre.a0;
        } else {
            e(fpeVar, xl1Var);
        }
    }
}
