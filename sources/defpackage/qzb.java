package defpackage;
public enum qzb extends x1c {
    public qzb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            hzbVar.d(false);
            hzbVar.c = x1c.I;
            return;
        }
        hzbVar.h("</");
        hzbVar.c = x1c.f;
    }
}
