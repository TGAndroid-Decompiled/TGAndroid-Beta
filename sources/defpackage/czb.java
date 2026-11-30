package defpackage;
public enum czb extends p0c {
    public czb() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        bzb bzbVar = p0c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        kyb kybVar = p0c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        zxbVar.c = p0c.a0;
                                        return;
                                    case '>':
                                        zxbVar.k();
                                        zxbVar.c = kybVar;
                                        return;
                                    default:
                                        zxbVar.i.A();
                                        kk1Var.q();
                                        zxbVar.c = bzbVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            zxbVar.l(this);
                            zxbVar.c = kybVar;
                            return;
                        }
                    } else {
                        zxbVar.c = p0c.f0;
                        return;
                    }
                }
                zxbVar.m(this);
                zxbVar.i.A();
                zxbVar.i.u(d);
                zxbVar.c = bzbVar;
                return;
            }
            return;
        }
        zxbVar.m(this);
        zxbVar.i.u((char) 65533);
        zxbVar.c = bzbVar;
    }
}
