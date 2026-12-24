package defpackage;
public enum jhc extends rhc {
    public jhc() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        char d = on1Var.d();
        if (d != 0) {
            if (d != '\'') {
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
