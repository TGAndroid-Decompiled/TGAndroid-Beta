package defpackage;
public enum uzb extends s1c {
    public uzb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            czbVar.d(false);
            xyb xybVar = czbVar.i;
            char i = wk1Var.i();
            xybVar.getClass();
            xybVar.y(String.valueOf(i));
            czbVar.h.append(wk1Var.i());
            czbVar.a(s1c.Q);
            return;
        }
        czbVar.h("</");
        czbVar.c = s1c.L;
    }
}
