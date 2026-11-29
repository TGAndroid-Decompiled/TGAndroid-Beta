package defpackage;
public enum uxb extends szb {
    public uxb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            cxbVar.d(false);
            xwb xwbVar = cxbVar.i;
            char i = il1Var.i();
            xwbVar.getClass();
            xwbVar.y(String.valueOf(i));
            cxbVar.h.append(il1Var.i());
            cxbVar.a(szb.Q);
            return;
        }
        cxbVar.h("</");
        cxbVar.c = szb.L;
    }
}
