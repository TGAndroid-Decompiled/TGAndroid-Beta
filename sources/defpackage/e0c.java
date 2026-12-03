package defpackage;
public enum e0c extends q2c {
    public e0c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(a0c a0cVar, kl1 kl1Var) {
        a0cVar.h("</".concat(a0cVar.h.toString()));
        kl1Var.q();
        a0cVar.c = q2c.c;
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.o()) {
            String e = kl1Var.e();
            a0cVar.i.y(e);
            a0cVar.h.append(e);
            return;
        }
        char d = kl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(a0cVar, kl1Var);
                } else if (a0cVar.n()) {
                    a0cVar.k();
                    a0cVar.c = q2c.a;
                } else {
                    e(a0cVar, kl1Var);
                }
            } else if (a0cVar.n()) {
                a0cVar.c = q2c.f0;
            } else {
                e(a0cVar, kl1Var);
            }
        } else if (a0cVar.n()) {
            a0cVar.c = q2c.X;
        } else {
            e(a0cVar, kl1Var);
        }
    }
}
