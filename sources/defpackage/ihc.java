package defpackage;
public enum ihc extends rhc {
    public ihc() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        char d = on1Var.d();
        if (d != 0) {
            if (d != '\"') {
                mfc mfcVar = rhc.a;
                if (d != '>') {
                    if (d != 65535) {
                        secVar.g.append(d);
                        return;
                    }
                    bfcVar.l(this);
                    bfcVar.j();
                    bfcVar.c = mfcVar;
                    return;
                }
                bfcVar.m(this);
                bfcVar.j();
                bfcVar.c = mfcVar;
                return;
            }
            bfcVar.c = rhc.F0;
            return;
        }
        bfcVar.m(this);
        secVar.g.append((char) 65533);
    }
}
