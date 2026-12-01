package defpackage;
public enum jzb extends v1c {
    public jzb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(fzb fzbVar, wk1 wk1Var) {
        fzbVar.h("</".concat(fzbVar.h.toString()));
        wk1Var.q();
        fzbVar.c = v1c.c;
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            String e = wk1Var.e();
            fzbVar.i.y(e);
            fzbVar.h.append(e);
            return;
        }
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(fzbVar, wk1Var);
                } else if (fzbVar.n()) {
                    fzbVar.k();
                    fzbVar.c = v1c.a;
                } else {
                    e(fzbVar, wk1Var);
                }
            } else if (fzbVar.n()) {
                fzbVar.c = v1c.f0;
            } else {
                e(fzbVar, wk1Var);
            }
        } else if (fzbVar.n()) {
            fzbVar.c = v1c.X;
        } else {
            e(fzbVar, wk1Var);
        }
    }
}
