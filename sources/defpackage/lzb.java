package defpackage;
public enum lzb extends v1c {
    public lzb() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            fzbVar.d(false);
            fzbVar.c = v1c.F;
            return;
        }
        fzbVar.h("</");
        fzbVar.c = v1c.e;
    }
}
