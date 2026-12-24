package defpackage;
public enum ugc extends rhc {
    public ugc() {
        super("CommentEndBang", 49);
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
                        StringBuilder sb = recVar.e;
                        sb.append("--!");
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
            recVar.e.append("--!");
            bfcVar.c = rhc.o0;
            return;
        }
        bfcVar.m(this);
        StringBuilder sb2 = recVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        bfcVar.c = qgcVar;
    }
}
