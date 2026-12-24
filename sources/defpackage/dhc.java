package defpackage;
public enum dhc extends rhc {
    public dhc() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    mfc mfcVar = rhc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            bfcVar.m(this);
                            bfcVar.c = rhc.G0;
                            return;
                        }
                        bfcVar.l(this);
                        bfcVar.j();
                        bfcVar.c = mfcVar;
                        return;
                    }
                    bfcVar.j();
                    bfcVar.c = mfcVar;
                    return;
                }
                bfcVar.m(this);
                bfcVar.c = rhc.E0;
                return;
            }
            bfcVar.m(this);
            bfcVar.c = rhc.D0;
            return;
        }
        bfcVar.c = rhc.A0;
    }
}
