package defpackage;
public enum eec extends hgc {
    public eec() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.m('-')) {
            rdcVar.f('-');
            rdcVar.a(hgc.Q);
            return;
        }
        rdcVar.c = hgc.f;
    }
}
