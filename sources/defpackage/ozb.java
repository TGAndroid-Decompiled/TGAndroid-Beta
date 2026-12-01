package defpackage;
public enum ozb extends v1c {
    public ozb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            fzbVar.d(false);
            fzbVar.c = v1c.I;
            return;
        }
        fzbVar.h("</");
        fzbVar.c = v1c.f;
    }
}
