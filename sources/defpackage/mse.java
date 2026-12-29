package defpackage;
public enum mse extends wue {
    public mse() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            gseVar.d(false);
            gseVar.c = wue.I;
            return;
        }
        gseVar.h("</");
        gseVar.c = wue.e;
    }
}
