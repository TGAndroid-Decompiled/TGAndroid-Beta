package defpackage;
public enum d1c extends q2c {
    public d1c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        c1c c1cVar = q2c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        l0c l0cVar = q2c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        a0cVar.c = q2c.a0;
                                        return;
                                    case '>':
                                        a0cVar.k();
                                        a0cVar.c = l0cVar;
                                        return;
                                    default:
                                        a0cVar.i.A();
                                        jl1Var.q();
                                        a0cVar.c = c1cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            a0cVar.l(this);
                            a0cVar.c = l0cVar;
                            return;
                        }
                    } else {
                        a0cVar.c = q2c.f0;
                        return;
                    }
                }
                a0cVar.m(this);
                a0cVar.i.A();
                a0cVar.i.u(d);
                a0cVar.c = c1cVar;
                return;
            }
            return;
        }
        a0cVar.m(this);
        a0cVar.i.u((char) 65533);
        a0cVar.c = c1cVar;
    }
}
