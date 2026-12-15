package defpackage;
public enum h4c extends t6c {
    public h4c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(d4c d4cVar, ul1 ul1Var) {
        d4cVar.h("</".concat(d4cVar.h.toString()));
        ul1Var.q();
        d4cVar.c = t6c.c;
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            String e = ul1Var.e();
            d4cVar.i.y(e);
            d4cVar.h.append(e);
            return;
        }
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(d4cVar, ul1Var);
                } else if (d4cVar.n()) {
                    d4cVar.k();
                    d4cVar.c = t6c.a;
                } else {
                    e(d4cVar, ul1Var);
                }
            } else if (d4cVar.n()) {
                d4cVar.c = t6c.f0;
            } else {
                e(d4cVar, ul1Var);
            }
        } else if (d4cVar.n()) {
            d4cVar.c = t6c.X;
        } else {
            e(d4cVar, ul1Var);
        }
    }
}
