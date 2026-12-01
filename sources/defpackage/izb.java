package defpackage;
public enum izb extends s1c {
    public izb() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            czbVar.d(false);
            czbVar.c = s1c.F;
            return;
        }
        czbVar.h("</");
        czbVar.c = s1c.e;
    }
}
