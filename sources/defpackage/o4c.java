package defpackage;
public enum o4c extends a7c {
    public o4c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(k4c k4cVar, ul1 ul1Var) {
        k4cVar.h("</".concat(k4cVar.h.toString()));
        ul1Var.q();
        k4cVar.c = a7c.c;
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            String e = ul1Var.e();
            k4cVar.i.y(e);
            k4cVar.h.append(e);
            return;
        }
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(k4cVar, ul1Var);
                } else if (k4cVar.n()) {
                    k4cVar.k();
                    k4cVar.c = a7c.a;
                } else {
                    e(k4cVar, ul1Var);
                }
            } else if (k4cVar.n()) {
                k4cVar.c = a7c.f0;
            } else {
                e(k4cVar, ul1Var);
            }
        } else if (k4cVar.n()) {
            k4cVar.c = a7c.X;
        } else {
            e(k4cVar, ul1Var);
        }
    }
}
