package defpackage;
public enum hzd extends u0e {
    public hzd() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        gzd gzdVar = u0e.b0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        pyd pydVar = u0e.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        eydVar.c = u0e.d0;
                                        return;
                                    case '>':
                                        eydVar.k();
                                        eydVar.c = pydVar;
                                        return;
                                    default:
                                        eydVar.i.A();
                                        in1Var.q();
                                        eydVar.c = gzdVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            eydVar.l(this);
                            eydVar.c = pydVar;
                            return;
                        }
                    } else {
                        eydVar.c = u0e.i0;
                        return;
                    }
                }
                eydVar.m(this);
                eydVar.i.A();
                eydVar.i.u(d);
                eydVar.c = gzdVar;
                return;
            }
            return;
        }
        eydVar.m(this);
        eydVar.i.u((char) 65533);
        eydVar.c = gzdVar;
    }
}
