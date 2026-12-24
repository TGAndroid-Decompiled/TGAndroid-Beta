package defpackage;
public enum g8c extends t9c {
    public g8c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        f8c f8cVar = t9c.Y;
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
                                        d7cVar.i.A();
                                        rl1Var.q();
                                        d7cVar.c = f8cVar;
                                        return;
                                }
                            } else {
                                return;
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
                d7cVar.i.A();
                d7cVar.i.u(d);
                d7cVar.c = f8cVar;
                return;
            }
            return;
        }
        d7cVar.m(this);
        d7cVar.i.u((char) 65533);
        d7cVar.c = f8cVar;
    }
}
