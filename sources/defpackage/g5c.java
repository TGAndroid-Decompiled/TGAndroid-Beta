package defpackage;
public enum g5c extends t6c {
    public g5c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        f5c f5cVar = t6c.Y;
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
                                        d4cVar.i.A();
                                        ul1Var.q();
                                        d4cVar.c = f5cVar;
                                        return;
                                }
                            } else {
                                return;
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
                d4cVar.i.A();
                d4cVar.i.u(d);
                d4cVar.c = f5cVar;
                return;
            }
            return;
        }
        d4cVar.m(this);
        d4cVar.i.u((char) 65533);
        d4cVar.c = f5cVar;
    }
}
