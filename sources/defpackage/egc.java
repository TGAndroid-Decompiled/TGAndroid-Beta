package defpackage;
public enum egc extends rhc {
    public egc() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        dgc dgcVar = rhc.b0;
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
                                        bfcVar.i.A();
                                        on1Var.q();
                                        bfcVar.c = dgcVar;
                                        return;
                                }
                            } else {
                                return;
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
                bfcVar.i.A();
                bfcVar.i.u(d);
                bfcVar.c = dgcVar;
                return;
            }
            return;
        }
        bfcVar.m(this);
        bfcVar.i.u((char) 65533);
        bfcVar.c = dgcVar;
    }
}
