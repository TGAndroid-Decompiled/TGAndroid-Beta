package defpackage;
public enum aec extends hgc {
    public aec() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            rdcVar.d(false);
            rdcVar.c = hgc.L;
            return;
        }
        rdcVar.h("</");
        rdcVar.c = hgc.f;
    }
}
