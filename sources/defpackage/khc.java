package defpackage;
public enum khc extends rhc {
    public khc() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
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
        }
    }
}
