package defpackage;
public enum lzb extends x1c {
    public lzb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(hzb hzbVar, wk1 wk1Var) {
        hzbVar.h("</".concat(hzbVar.h.toString()));
        wk1Var.q();
        hzbVar.c = x1c.c;
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            String e = wk1Var.e();
            hzbVar.i.y(e);
            hzbVar.h.append(e);
            return;
        }
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(hzbVar, wk1Var);
                } else if (hzbVar.n()) {
                    hzbVar.k();
                    hzbVar.c = x1c.a;
                } else {
                    e(hzbVar, wk1Var);
                }
            } else if (hzbVar.n()) {
                hzbVar.c = x1c.f0;
            } else {
                e(hzbVar, wk1Var);
            }
        } else if (hzbVar.n()) {
            hzbVar.c = x1c.X;
        } else {
            e(hzbVar, wk1Var);
        }
    }
}
