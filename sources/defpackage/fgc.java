package defpackage;
public enum fgc extends rhc {
    public fgc() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        jgc jgcVar = rhc.g0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        mfc mfcVar = rhc.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                bfcVar.m(this);
                                                bfcVar.k();
                                                bfcVar.c = mfcVar;
                                                return;
                                            default:
                                                on1Var.q();
                                                bfcVar.c = jgcVar;
                                                return;
                                        }
                                    } else {
                                        bfcVar.c = rhc.f0;
                                        return;
                                    }
                                } else {
                                    on1Var.q();
                                    bfcVar.c = jgcVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            bfcVar.l(this);
                            bfcVar.k();
                            bfcVar.c = mfcVar;
                            return;
                        }
                    }
                    bfcVar.m(this);
                    bfcVar.i.v(d);
                    bfcVar.c = jgcVar;
                    return;
                }
                bfcVar.c = rhc.e0;
                return;
            }
            return;
        }
        bfcVar.m(this);
        bfcVar.i.v((char) 65533);
        bfcVar.c = jgcVar;
    }
}
