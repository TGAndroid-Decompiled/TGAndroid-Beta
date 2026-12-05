package defpackage;
public enum s2c extends f4c {
    public s2c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        r2c r2cVar = f4c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        a2c a2cVar = f4c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        p1cVar.c = f4c.a0;
                                        return;
                                    case '>':
                                        p1cVar.k();
                                        p1cVar.c = a2cVar;
                                        return;
                                    default:
                                        p1cVar.i.A();
                                        jl1Var.q();
                                        p1cVar.c = r2cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            p1cVar.l(this);
                            p1cVar.c = a2cVar;
                            return;
                        }
                    } else {
                        p1cVar.c = f4c.f0;
                        return;
                    }
                }
                p1cVar.m(this);
                p1cVar.i.A();
                p1cVar.i.u(d);
                p1cVar.c = r2cVar;
                return;
            }
            return;
        }
        p1cVar.m(this);
        p1cVar.i.u((char) 65533);
        p1cVar.c = r2cVar;
    }
}
