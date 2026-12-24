package defpackage;
public enum qhc extends rhc {
    public qhc() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        boolean j = on1Var.j();
        mfc mfcVar = rhc.a;
        if (j) {
            bfcVar.l(this);
            bfcVar.h("</");
            bfcVar.c = mfcVar;
        } else if (on1Var.o()) {
            bfcVar.d(false);
            bfcVar.c = rhc.r;
        } else if (on1Var.m('>')) {
            bfcVar.m(this);
            bfcVar.a(mfcVar);
        } else {
            bfcVar.m(this);
            bfcVar.a(rhc.j0);
        }
    }
}
