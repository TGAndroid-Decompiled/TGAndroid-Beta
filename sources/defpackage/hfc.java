package defpackage;
public enum hfc extends rhc {
    public hfc() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            bfcVar.d(false);
            bfcVar.c = rhc.I;
            return;
        }
        bfcVar.h("</");
        bfcVar.c = rhc.e;
    }
}
