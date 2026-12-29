package defpackage;
public enum pse extends wue {
    public pse() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            gseVar.d(false);
            gseVar.c = wue.L;
            return;
        }
        gseVar.h("</");
        gseVar.c = wue.f;
    }
}
