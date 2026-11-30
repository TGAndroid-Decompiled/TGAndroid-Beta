package defpackage;
public enum azb extends p0c {
    public azb() {
        super("BeforeAttributeName", 33);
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
                                    case '=':
                                        break;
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
        zxbVar.i.A();
        kk1Var.q();
        zxbVar.c = bzbVar;
    }
}
