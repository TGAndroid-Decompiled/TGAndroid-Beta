package defpackage;
public enum nzb extends x1c {
    public nzb() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            hzbVar.d(false);
            hzbVar.c = x1c.F;
            return;
        }
        hzbVar.h("</");
        hzbVar.c = x1c.e;
    }
}
