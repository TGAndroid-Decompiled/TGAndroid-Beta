package defpackage;
public enum dzb extends p0c {
    public dzb() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        hzb hzbVar = p0c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        kyb kybVar = p0c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                zxbVar.m(this);
                                                zxbVar.k();
                                                zxbVar.c = kybVar;
                                                return;
                                            default:
                                                kk1Var.q();
                                                zxbVar.c = hzbVar;
                                                return;
                                        }
                                    } else {
                                        zxbVar.c = p0c.c0;
                                        return;
                                    }
                                } else {
                                    kk1Var.q();
                                    zxbVar.c = hzbVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            zxbVar.l(this);
                            zxbVar.k();
                            zxbVar.c = kybVar;
                            return;
                        }
                    }
                    zxbVar.m(this);
                    zxbVar.i.v(d);
                    zxbVar.c = hzbVar;
                    return;
                }
                zxbVar.c = p0c.b0;
                return;
            }
            return;
        }
        zxbVar.m(this);
        zxbVar.i.v((char) 65533);
        zxbVar.c = hzbVar;
    }
}
