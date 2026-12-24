package defpackage;
public enum kgc extends rhc {
    public kgc() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        cgc cgcVar = rhc.a0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                mfc mfcVar = rhc.a;
                if (d != '>') {
                    if (d != 65535) {
                        bfcVar.m(this);
                        on1Var.q();
                        bfcVar.c = cgcVar;
                        return;
                    }
                    bfcVar.l(this);
                    bfcVar.c = mfcVar;
                    return;
                }
                bfcVar.k();
                bfcVar.c = mfcVar;
                return;
            }
            bfcVar.c = rhc.i0;
            return;
        }
        bfcVar.c = cgcVar;
    }
}
