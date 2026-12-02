package defpackage;
public enum e0c extends q2c {
    public e0c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(a0c a0cVar, jl1 jl1Var) {
        a0cVar.h("</".concat(a0cVar.h.toString()));
        jl1Var.q();
        a0cVar.c = q2c.c;
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            String e = jl1Var.e();
            a0cVar.i.y(e);
            a0cVar.h.append(e);
            return;
        }
        char d = jl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(a0cVar, jl1Var);
                } else if (a0cVar.n()) {
                    a0cVar.k();
                    a0cVar.c = q2c.a;
                } else {
                    e(a0cVar, jl1Var);
                }
            } else if (a0cVar.n()) {
                a0cVar.c = q2c.f0;
            } else {
                e(a0cVar, jl1Var);
            }
        } else if (a0cVar.n()) {
            a0cVar.c = q2c.X;
        } else {
            e(a0cVar, jl1Var);
        }
    }
}
