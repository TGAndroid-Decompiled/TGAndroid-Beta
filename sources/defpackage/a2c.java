package defpackage;
public enum a2c extends m4c {
    public a2c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(w1c w1cVar, pl1 pl1Var) {
        w1cVar.h("</".concat(w1cVar.h.toString()));
        pl1Var.q();
        w1cVar.c = m4c.c;
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            String e = pl1Var.e();
            w1cVar.i.y(e);
            w1cVar.h.append(e);
            return;
        }
        char d = pl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(w1cVar, pl1Var);
                } else if (w1cVar.n()) {
                    w1cVar.k();
                    w1cVar.c = m4c.a;
                } else {
                    e(w1cVar, pl1Var);
                }
            } else if (w1cVar.n()) {
                w1cVar.c = m4c.f0;
            } else {
                e(w1cVar, pl1Var);
            }
        } else if (w1cVar.n()) {
            w1cVar.c = m4c.X;
        } else {
            e(w1cVar, pl1Var);
        }
    }
}
