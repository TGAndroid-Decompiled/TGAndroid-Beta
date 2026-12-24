package defpackage;
public enum lgc extends rhc {
    public lgc() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        mfc mfcVar = rhc.a;
        if (d != '>') {
            if (d != 65535) {
                bfcVar.m(this);
                on1Var.q();
                bfcVar.c = rhc.a0;
                return;
            }
            bfcVar.l(this);
            bfcVar.c = mfcVar;
            return;
        }
        bfcVar.i.l = true;
        bfcVar.k();
        bfcVar.c = mfcVar;
    }
}
