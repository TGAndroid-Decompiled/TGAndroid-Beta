package defpackage;
public enum o3c extends a5c {
    public o3c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        s3c s3cVar = a5c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        v2c v2cVar = a5c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                k2cVar.m(this);
                                                k2cVar.k();
                                                k2cVar.c = v2cVar;
                                                return;
                                            default:
                                                rl1Var.q();
                                                k2cVar.c = s3cVar;
                                                return;
                                        }
                                    } else {
                                        k2cVar.c = a5c.c0;
                                        return;
                                    }
                                } else {
                                    rl1Var.q();
                                    k2cVar.c = s3cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            k2cVar.l(this);
                            k2cVar.k();
                            k2cVar.c = v2cVar;
                            return;
                        }
                    }
                    k2cVar.m(this);
                    k2cVar.i.v(d);
                    k2cVar.c = s3cVar;
                    return;
                }
                k2cVar.c = a5c.b0;
                return;
            }
            return;
        }
        k2cVar.m(this);
        k2cVar.i.v((char) 65533);
        k2cVar.c = s3cVar;
    }
}
