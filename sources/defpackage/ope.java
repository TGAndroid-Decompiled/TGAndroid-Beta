package defpackage;
public enum ope extends vre {
    public ope() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            fpeVar.d(false);
            fpeVar.c = vre.L;
            return;
        }
        fpeVar.h("</");
        fpeVar.c = vre.f;
    }
}
