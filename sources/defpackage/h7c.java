package defpackage;
public enum h7c extends t9c {
    public h7c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(d7c d7cVar, rl1 rl1Var) {
        d7cVar.h("</".concat(d7cVar.h.toString()));
        rl1Var.q();
        d7cVar.c = t9c.c;
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            String e = rl1Var.e();
            d7cVar.i.y(e);
            d7cVar.h.append(e);
            return;
        }
        char d = rl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(d7cVar, rl1Var);
                } else if (d7cVar.n()) {
                    d7cVar.k();
                    d7cVar.c = t9c.a;
                } else {
                    e(d7cVar, rl1Var);
                }
            } else if (d7cVar.n()) {
                d7cVar.c = t9c.f0;
            } else {
                e(d7cVar, rl1Var);
            }
        } else if (d7cVar.n()) {
            d7cVar.c = t9c.X;
        } else {
            e(d7cVar, rl1Var);
        }
    }
}
