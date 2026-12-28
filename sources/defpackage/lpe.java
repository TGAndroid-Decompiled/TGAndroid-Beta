package defpackage;
public enum lpe extends vre {
    public lpe() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            fpeVar.d(false);
            fpeVar.c = vre.I;
            return;
        }
        fpeVar.h("</");
        fpeVar.c = vre.e;
    }
}
