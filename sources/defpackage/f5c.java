package defpackage;
public enum f5c extends t6c {
    public f5c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        String h = ul1Var.h(t6c.H0);
        x3c x3cVar = d4cVar.i;
        String str = x3cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        x3cVar.g = h;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        o4c o4cVar = t6c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        d4cVar.c = t6c.a0;
                                        return;
                                    case '>':
                                        d4cVar.k();
                                        d4cVar.c = o4cVar;
                                        return;
                                    default:
                                        d4cVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            d4cVar.l(this);
                            d4cVar.c = o4cVar;
                            return;
                        }
                    } else {
                        d4cVar.c = t6c.f0;
                        return;
                    }
                }
                d4cVar.m(this);
                d4cVar.i.u(d);
                return;
            }
            d4cVar.c = t6c.Z;
            return;
        }
        d4cVar.m(this);
        d4cVar.i.u((char) 65533);
    }
}
