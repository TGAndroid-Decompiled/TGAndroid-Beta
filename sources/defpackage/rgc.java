package defpackage;
public enum rgc extends rhc {
    public rgc() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        rec recVar = bfcVar.n;
        char d = on1Var.d();
        qgc qgcVar = rhc.n0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = recVar.e;
                    sb.append('-');
                    sb.append(d);
                    bfcVar.c = qgcVar;
                    return;
                }
                bfcVar.l(this);
                bfcVar.i();
                bfcVar.c = rhc.a;
                return;
            }
            bfcVar.c = rhc.p0;
            return;
        }
        bfcVar.m(this);
        StringBuilder sb2 = recVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        bfcVar.c = qgcVar;
    }
}
