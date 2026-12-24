package defpackage;
public enum kfc extends rhc {
    public kfc() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            bfcVar.d(false);
            bfcVar.c = rhc.L;
            return;
        }
        bfcVar.h("</");
        bfcVar.c = rhc.f;
    }
}
