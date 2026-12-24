package defpackage;
public enum f8c extends t9c {
    public f8c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        String h = rl1Var.h(t9c.H0);
        y6c y6cVar = d7cVar.i;
        String str = y6cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        y6cVar.g = h;
        char d = rl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        o7c o7cVar = t9c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        d7cVar.c = t9c.a0;
                                        return;
                                    case '>':
                                        d7cVar.k();
                                        d7cVar.c = o7cVar;
                                        return;
                                    default:
                                        d7cVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            d7cVar.l(this);
                            d7cVar.c = o7cVar;
                            return;
                        }
                    } else {
                        d7cVar.c = t9c.f0;
                        return;
                    }
                }
                d7cVar.m(this);
                d7cVar.i.u(d);
                return;
            }
            d7cVar.c = t9c.Z;
            return;
        }
        d7cVar.m(this);
        d7cVar.i.u((char) 65533);
    }
}
