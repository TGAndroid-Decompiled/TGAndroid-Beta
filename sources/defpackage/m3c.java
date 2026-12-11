package defpackage;
public enum m3c extends a5c {
    public m3c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String h = rl1Var.h(a5c.H0);
        f2c f2cVar = k2cVar.i;
        String str = f2cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        f2cVar.g = h;
        char d = rl1Var.d();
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
                                        k2cVar.i.u(d);
                                        return;
                                }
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
                k2cVar.i.u(d);
                return;
            }
            k2cVar.c = a5c.Z;
            return;
        }
        k2cVar.m(this);
        k2cVar.i.u((char) 65533);
    }
}
