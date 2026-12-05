package defpackage;
public enum r2c extends f4c {
    public r2c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        String h = jl1Var.h(f4c.H0);
        k1c k1cVar = p1cVar.i;
        String str = k1cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        k1cVar.g = h;
        char d = jl1Var.d();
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
                                        p1cVar.i.u(d);
                                        return;
                                }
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
                p1cVar.i.u(d);
                return;
            }
            p1cVar.c = f4c.Z;
            return;
        }
        p1cVar.m(this);
        p1cVar.i.u((char) 65533);
    }
}
