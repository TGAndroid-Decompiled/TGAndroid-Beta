package defpackage;
public enum lhc extends rhc {
    public lhc() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        mfc mfcVar = rhc.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            bfcVar.j();
            bfcVar.c = mfcVar;
            return;
        }
        bfcVar.j();
        bfcVar.c = mfcVar;
    }
}
