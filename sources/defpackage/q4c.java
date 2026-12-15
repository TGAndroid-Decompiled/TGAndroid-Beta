package defpackage;
public enum q4c extends c7c {
    public q4c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(m4c m4cVar, ul1 ul1Var) {
        m4cVar.h("</".concat(m4cVar.h.toString()));
        ul1Var.q();
        m4cVar.c = c7c.c;
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            String e = ul1Var.e();
            m4cVar.i.y(e);
            m4cVar.h.append(e);
            return;
        }
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(m4cVar, ul1Var);
                } else if (m4cVar.n()) {
                    m4cVar.k();
                    m4cVar.c = c7c.a;
                } else {
                    e(m4cVar, ul1Var);
                }
            } else if (m4cVar.n()) {
                m4cVar.c = c7c.f0;
            } else {
                e(m4cVar, ul1Var);
            }
        } else if (m4cVar.n()) {
            m4cVar.c = c7c.X;
        } else {
            e(m4cVar, ul1Var);
        }
    }
}
