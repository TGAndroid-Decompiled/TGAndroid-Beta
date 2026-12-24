package defpackage;
public enum sgc extends rhc {
    public sgc() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        rec recVar = bfcVar.n;
        char d = on1Var.d();
        qgc qgcVar = rhc.n0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    mfc mfcVar = rhc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            bfcVar.m(this);
                            StringBuilder sb = recVar.e;
                            sb.append("--");
                            sb.append(d);
                            bfcVar.c = qgcVar;
                            return;
                        }
                        bfcVar.l(this);
                        bfcVar.i();
                        bfcVar.c = mfcVar;
                        return;
                    }
                    bfcVar.i();
                    bfcVar.c = mfcVar;
                    return;
                }
                bfcVar.m(this);
                recVar.e.append('-');
                return;
            }
            bfcVar.m(this);
            bfcVar.c = rhc.q0;
            return;
        }
        bfcVar.m(this);
        StringBuilder sb2 = recVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        bfcVar.c = qgcVar;
    }
}
