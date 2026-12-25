package defpackage;
public enum jec extends hgc {
    public jec() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            rdcVar.d(false);
            mdc mdcVar = rdcVar.i;
            char i = mn1Var.i();
            mdcVar.getClass();
            mdcVar.y(String.valueOf(i));
            rdcVar.h.append(mn1Var.i());
            rdcVar.a(hgc.T);
            return;
        }
        rdcVar.h("</");
        rdcVar.c = hgc.O;
    }
}
