package defpackage;
public enum gzd extends u0e {
    public gzd() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        String h = in1Var.h(u0e.K0);
        zxd zxdVar = eydVar.i;
        String str = zxdVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        zxdVar.g = h;
        char d = in1Var.d();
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
                                        eydVar.i.u(d);
                                        return;
                                }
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
                eydVar.i.u(d);
                return;
            }
            eydVar.c = u0e.c0;
            return;
        }
        eydVar.m(this);
        eydVar.i.u((char) 65533);
    }
}
