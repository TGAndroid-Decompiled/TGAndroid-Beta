package defpackage;
public enum dgc extends rhc {
    public dgc() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        String h = on1Var.h(rhc.K0);
        wec wecVar = bfcVar.i;
        String str = wecVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        wecVar.g = h;
        char d = on1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        mfc mfcVar = rhc.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        bfcVar.c = rhc.d0;
                                        return;
                                    case '>':
                                        bfcVar.k();
                                        bfcVar.c = mfcVar;
                                        return;
                                    default:
                                        bfcVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            bfcVar.l(this);
                            bfcVar.c = mfcVar;
                            return;
                        }
                    } else {
                        bfcVar.c = rhc.i0;
                        return;
                    }
                }
                bfcVar.m(this);
                bfcVar.i.u(d);
                return;
            }
            bfcVar.c = rhc.c0;
            return;
        }
        bfcVar.m(this);
        bfcVar.i.u((char) 65533);
    }
}
