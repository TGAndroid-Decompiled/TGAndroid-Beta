package defpackage;
public enum tfc extends rhc {
    public tfc() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            bfcVar.d(false);
            wec wecVar = bfcVar.i;
            char i = on1Var.i();
            wecVar.getClass();
            wecVar.y(String.valueOf(i));
            bfcVar.h.append(on1Var.i());
            bfcVar.a(rhc.T);
            return;
        }
        bfcVar.h("</");
        bfcVar.c = rhc.O;
    }
}
