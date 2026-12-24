package defpackage;
public enum chc extends rhc {
    public chc() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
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
                        secVar.f.append(d);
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
            bfcVar.c = rhc.z0;
            return;
        }
        bfcVar.m(this);
        secVar.f.append((char) 65533);
    }
}
