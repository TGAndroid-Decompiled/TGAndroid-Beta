package defpackage;
public enum n3c extends a5c {
    public n3c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        m3c m3cVar = a5c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        v2c v2cVar = a5c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        k2cVar.c = a5c.a0;
                                        return;
                                    case '>':
                                        k2cVar.k();
                                        k2cVar.c = v2cVar;
                                        return;
                                    default:
                                        k2cVar.i.A();
                                        rl1Var.q();
                                        k2cVar.c = m3cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            k2cVar.l(this);
                            k2cVar.c = v2cVar;
                            return;
                        }
                    } else {
                        k2cVar.c = a5c.f0;
                        return;
                    }
                }
                k2cVar.m(this);
                k2cVar.i.A();
                k2cVar.i.u(d);
                k2cVar.c = m3cVar;
                return;
            }
            return;
        }
        k2cVar.m(this);
        k2cVar.i.u((char) 65533);
        k2cVar.c = m3cVar;
    }
}
