package defpackage;
public enum pgc extends rhc {
    public pgc() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        rec recVar = bfcVar.n;
        char d = on1Var.d();
        qgc qgcVar = rhc.n0;
        if (d != 0) {
            if (d != '-') {
                mfc mfcVar = rhc.a;
                if (d != '>') {
                    if (d != 65535) {
                        recVar.e.append(d);
                        bfcVar.c = qgcVar;
                        return;
                    }
                    bfcVar.l(this);
                    bfcVar.i();
                    bfcVar.c = mfcVar;
                    return;
                }
                bfcVar.m(this);
                bfcVar.i();
                bfcVar.c = mfcVar;
                return;
            }
            bfcVar.c = rhc.m0;
            return;
        }
        bfcVar.m(this);
        recVar.e.append((char) 65533);
        bfcVar.c = qgcVar;
    }
}
