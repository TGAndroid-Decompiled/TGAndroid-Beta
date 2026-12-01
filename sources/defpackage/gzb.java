package defpackage;
public enum gzb extends s1c {
    public gzb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(czb czbVar, wk1 wk1Var) {
        czbVar.h("</".concat(czbVar.h.toString()));
        wk1Var.q();
        czbVar.c = s1c.c;
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            String e = wk1Var.e();
            czbVar.i.y(e);
            czbVar.h.append(e);
            return;
        }
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(czbVar, wk1Var);
                } else if (czbVar.n()) {
                    czbVar.k();
                    czbVar.c = s1c.a;
                } else {
                    e(czbVar, wk1Var);
                }
            } else if (czbVar.n()) {
                czbVar.c = s1c.f0;
            } else {
                e(czbVar, wk1Var);
            }
        } else if (czbVar.n()) {
            czbVar.c = s1c.X;
        } else {
            e(czbVar, wk1Var);
        }
    }
}
