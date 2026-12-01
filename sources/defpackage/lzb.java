package defpackage;
public enum lzb extends s1c {
    public lzb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            czbVar.d(false);
            czbVar.c = s1c.I;
            return;
        }
        czbVar.h("</");
        czbVar.c = s1c.f;
    }
}
